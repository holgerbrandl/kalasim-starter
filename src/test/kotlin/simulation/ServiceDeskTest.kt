package simulation

import kotlin.test.*
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes
import kotlin.time.DurationUnit

class ServiceDeskTest {

    @Test
    fun `no customer gets lost`() {
        for (seed in 1..20) with(simulate(seed = seed)) {
            assertTrue(arrived > 0)
            assertEquals(arrived, waiting + inService + served)
        }
    }

    @Test
    fun `the same seed gives the same result`() {
        assertEquals(simulate(seed = 42), simulate(seed = 42))
    }

    @Test
    fun `days differ from each other`() {
        // Fails if seeds are ignored, or if days are almost identical
        val arrivals = (1..20).map { simulate(seed = it).arrived }
        assertTrue(arrivals.max() - arrivals.min() >= 20, "Arrivals per day: $arrivals")
    }

    @Test
    fun `more clerks reduce the wait`() {
        val waits = (2..4).map { clerks -> (1..50).map { simulate(DeskConfig(clerks), it).meanWait.inWholeSeconds }.average() }
        assertEquals(waits.sortedDescending(), waits)
    }

    @Test
    fun `the mean wait with one clerk matches queueing theory`() {
        val config = DeskConfig(clerks = 1, interArrivalTime = 10.minutes, meanServiceTime = 6.minutes, openingHours = 1000.days)
        val meanWait = simulate(config).meanWait.toDouble(DurationUnit.MINUTES)

        // M/M/1: utilization / (1 - utilization) * mean service time = 0.6 / 0.4 * 6 minutes
        assertEquals(9.0, meanWait, absoluteTolerance = 0.45)
    }
}
