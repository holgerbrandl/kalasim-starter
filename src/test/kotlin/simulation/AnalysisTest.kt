package simulation

import org.jetbrains.kotlinx.dataframe.DataFrame
import org.jetbrains.kotlinx.dataframe.api.*
import org.jetbrains.kotlinx.dataframe.io.readCsv
import org.jetbrains.kotlinx.dataframe.io.readExcel
import java.util.Locale
import kotlin.io.path.createTempDirectory
import kotlin.test.*
import kotlin.time.Duration.Companion.days

/** An error in the analysis is as bad as an error in the model, and harder to notice. */
class AnalysisTest {
    private val experiment = Experiment(options = 1..2, seeds = 1..3, duration = 10.days)

    @Test
    fun `there is one row per run, and one per option`() {
        assertEquals(2 * 3, experiment.runs.rowsCount())
        assertEquals(listOf<Any?>(1, 2), experiment.summary["atms"].toList())
    }

    @Test
    fun `the customers in the table have the same mean wait as in the model`() {
        val waits = experiment.visits.filter { "atms"<Int>() == 1 }["wait"].toList().map { it as Double }
        val run = experiment.runs.first { "atms"<Int>() == 1 && "seed"<Int>() == 1 }

        assertEquals(run["customers"], waits.size)
        assertEquals(run["meanWait"] as Double, waits.average(), absoluteTolerance = 0.1)
    }

    @Test
    fun `the interval for one ATM contains the value from queueing theory`() {
        val oneAtm = Experiment(options = 1..1, seeds = 1..20).summary.first()
        assertTrue(9.0 in (oneAtm["lower"] as Double)..(oneAtm["upper"] as Double), "$oneAtm")
    }

    @Test
    fun `the exported files contain all rows, and the charts are created`() {
        val directory = createTempDirectory("results").toFile()
        try {
            experiment.export(directory)
            experiment.saveCharts(directory)

            // Without a locale, a computer with German settings reads 7.09 as 7.09E15
            val english = ParserOptions(locale = Locale.ENGLISH)
            val csv = DataFrame.readCsv(directory.resolve("runs.csv"), parserOptions = english)
            val excel = DataFrame.readExcel(directory.resolve("results.xlsx"), sheetName = "Runs")
            val expected = experiment.runs["meanWait"].toList()

            assertEquals(expected, csv["meanWait"].toList())
            assertEquals(expected, excel["meanWait"].toList())
            assertEquals(experiment.visits.rowsCount(), DataFrame.readCsv(directory.resolve("visits.csv")).rowsCount())
            assertEquals(3, directory.listFiles { file -> file.extension == "png" && file.length() > 0 }!!.size)
        } finally {
            directory.deleteRecursively()
        }
    }
}
