package simulation

import org.apache.commons.math3.distribution.TDistribution
import org.jetbrains.kotlinx.dataframe.api.*
import org.jetbrains.kotlinx.dataframe.io.writeCsv
import org.jetbrains.kotlinx.dataframe.io.writeExcel
import java.io.File
import kotlin.math.sqrt
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days
import kotlin.time.DurationUnit.HOURS
import kotlin.time.DurationUnit.MINUTES

// Compares the options (step 5), and provides the results as tables. Waiting times are in minutes.

/** One row per simulation run. */
data class Run(val atms: Int, val seed: Int, val customers: Int, val meanWait: Double, val utilization: Double)

/** One row per customer who has been served. */
data class Visit(
    val atms: Int, val customer: String, val arrivalHour: Double,
    val wait: Double, val service: Double
)

/** One row per change of the queue. [waiting] is valid from [hour] until the next row. */
data class QueueLength(val atms: Int, val hour: Double, val waiting: Int)

/** Simulates each number of ATMs with the same seeds. Customers and queues are kept for the first seed only. */
class Experiment(options: IntRange = 1..3, seeds: IntRange = 1..20, duration: Duration = 100.days) {

    private val simulations = options.flatMap { atms ->
        seeds.map { seed -> AtmQueue(AtmConfig(atms = atms), seed).apply { run(duration) } }
    }
    private val firstRuns = simulations.filter { it.seed == seeds.first }

    val runs = simulations.map { it.toRun() }.toDataFrame()
    val visits = firstRuns.flatMap { it.toVisits() }.toDataFrame()
    val queue = firstRuns.flatMap { it.toQueueLengths() }.toDataFrame()

    /** One row per option: the average over all runs, with a 95% confidence interval. */
    val summary = runs.groupBy("atms").aggregate {
        val mean = mean("meanWait")
        val margin = tQuantile(count()) * std("meanWait") / sqrt(count().toDouble())

        count() into "runs"
        mean into "meanWait"
        mean - margin into "lower"
        mean + margin into "upper"
        mean("utilization") into "utilization"
    }
}

/** For a few runs, 1.96 would give an interval that is too narrow. */
private fun tQuantile(runs: Int) = TDistribution(runs - 1.0).inverseCumulativeProbability(0.975)

// kalasim records each use of a resource, and the length of its queue. There is no need to count anything in the model.

private fun AtmQueue.toRun() = Run(
    config.atms, seed, atm.activities.size, meanWait,
    utilization = atm.claimedTimeline.statistics().mean!! / config.atms
)

private fun AtmQueue.toVisits() = atm.activities.map {
    Visit(
        config.atms, it.requester.name,
        arrivalHour = (it.requested - startDate).toDouble(HOURS),
        wait = (it.honored - it.requested).toDouble(MINUTES),
        service = (it.released - it.honored).toDouble(MINUTES)
    )
}

private fun AtmQueue.toQueueLengths() = atm.requesters.sizeTimeline.statsData().run {
    timepoints.zip(values) { time, waiting -> QueueLength(config.atms, (time - startDate).toDouble(HOURS), waiting) }
}

/** Writes CSV files for other tools, and an Excel workbook with one sheet per table. */
fun Experiment.export(directory: File) {
    directory.mkdirs()

    summary.writeCsv(directory.resolve("summary.csv"))
    runs.writeCsv(directory.resolve("runs.csv"))
    visits.writeCsv(directory.resolve("visits.csv"))

    val workbook = directory.resolve("results.xlsx")
    summary.writeExcel(workbook, sheetName = "Summary")
    runs.writeExcel(workbook, sheetName = "Runs", keepFile = true)
    visits.writeExcel(workbook, sheetName = "Visits", keepFile = true)
}
