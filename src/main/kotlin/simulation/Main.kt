package simulation

import org.jetbrains.kotlinx.dataframe.api.print
import org.kalasim.enableComponentLogger
import java.io.File
import kotlin.time.Duration.Companion.minutes

fun main() {
    println("What happens in the first 30 minutes?")
    AtmQueue().apply { enableComponentLogger() }.run(30.minutes)

    println("\nHow many ATMs do we need, so that customers wait for less than 5 minutes?")
    val experiment = Experiment()
    experiment.summary.print()

    val results = File("results")
    experiment.export(results)
    experiment.saveCharts(results)
    println("Tables and charts: ${results.absolutePath}")
}
