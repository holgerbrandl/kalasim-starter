package simulation

import kotlin.test.*
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours

/** The checks from step 8 of REQUIREMENTS.md, and a check for repeatable results. */
class AtmQueueTest {

    @Test
    fun `no customer gets lost`() {
        val simulation = AtmQueue().apply { run(8.hours) }
        val customers = simulation.customers.history
        val done = customers.count { it.isData }

        assertTrue(done > 0)
        assertEquals(customers.size, simulation.atm.requesters.size + simulation.atm.claimers.size + done)
    }

    @Test
    fun `with one ATM, the mean wait matches queueing theory`() {
        val simulation = AtmQueue().apply { run(1000.days) }

        // M/M/1 queue: utilization / (1 - utilization) * mean service time = 0.6 / 0.4 * 6 minutes
        assertEquals(9.0, simulation.meanWait, absoluteTolerance = 0.45)
    }

    @Test
    fun `a second ATM reduces the wait`() {
        val waits = (1..2).map { AtmQueue(AtmConfig(atms = it)).apply { run(30.days) }.meanWait }
        assertTrue(waits[1] < waits[0], "Mean waits: $waits")
    }

    @Test
    fun `the same seed gives the same result, and other seeds do not`() {
        fun meanWait(seed: Int) = AtmQueue(seed = seed).apply { run(1.days) }.meanWait

        assertEquals(meanWait(seed = 1), meanWait(seed = 1))
        assertNotEquals(meanWait(seed = 1), meanWait(seed = 2))
    }
}
