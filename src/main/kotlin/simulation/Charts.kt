package simulation

import org.jetbrains.kotlinx.dataframe.api.*
import org.jetbrains.kotlinx.kandy.dsl.categorical
import org.jetbrains.kotlinx.kandy.dsl.plot
import org.jetbrains.kotlinx.kandy.letsplot.export.save
import org.jetbrains.kotlinx.kandy.letsplot.feature.layout
import org.jetbrains.kotlinx.kandy.letsplot.layers.*
import org.jetbrains.kotlinx.kandy.letsplot.settings.LineType
import org.jetbrains.kotlinx.kandy.util.color.Color
import java.io.File

// Charts with kandy. Each one answers a question, which is also its title.

private val lightBlue = Color.hex("#86b6ef")
private val blue = Color.hex("#2a78d6")
private val darkBlue = Color.hex("#104281")
private val gray = Color.hex("#6b7280")

/** The objective (step 7): customers should wait for less than 5 minutes on average. */
private const val TARGET = 5.0

private fun label(atms: Any?) = if (atms == 1) "1 ATM" else "$atms ATMs"

fun Experiment.saveCharts(directory: File) {
    waitByOption().save("wait_by_option.png", path = directory.path)
    longWaits().save("long_waits.png", path = directory.path)
    queueOnFirstDays().save("queue.png", path = directory.path)
}

/** Which option meets the target, and how much do the runs differ? */
private fun Experiment.waitByOption() = runs.convert("atms").with { label(it) }.plot {
    points {
        x("atms")
        y("meanWait") { axis.name = "Mean wait (min)" }
        color = blue
        size = 3.0
        alpha = 0.5
    }
    hLine {
        yIntercept.constant(TARGET)
        color = gray
        type = LineType.DASHED
    }
    layout {
        title = "How many ATMs keep the mean wait below 5 minutes?"
        subtitle = "One point per simulation run. Dashed line: target."
        xAxisLabel = ""
        size = 700 to 400
    }
}

/** An average hides the unlucky customers: how many wait for a long time? */
private fun Experiment.longWaits() = visits.groupBy("atms").aggregate {
    for (limit in listOf(5, 10, 20, 30)) {
        100.0 * count { "wait"<Double>() > limit } / count() into "> $limit min"
    }
}.gather { cols { it.name() != "atms" } }.into("limit", "share").convert("atms").with { label(it) }.plot {
    bars {
        x("limit") { axis.name = "Waiting time" }
        y("share") { axis.name = "Customers (%)" }
        fillColor("atms") {
            scale = categorical("1 ATM" to lightBlue, "2 ATMs" to blue, "3 ATMs" to darkBlue)
            legend.name = ""
        }
    }
    layout {
        title = "How many customers have to wait for a long time?"
        subtitle = "Share of the customers in the first run"
        size = 700 to 400
    }
}

/** What does the queue look like on the first two days? */
private fun Experiment.queueOnFirstDays() = queue.filter { "hour"<Double>() <= 48 && "atms"<Int>() == 1 }.plot {
    step {
        x("hour") { axis.name = "Simulated hours" }
        y("waiting") { axis.name = "Waiting customers" }
        color = blue
    }
    layout {
        title = "How does the queue develop with one ATM?"
        subtitle = "First two days of the first run"
        size = 700 to 300
    }
}
