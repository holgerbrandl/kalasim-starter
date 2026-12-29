package simulation

import org.kalasim.*
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

// Example model for the ATM in REQUIREMENTS.md. Replace it with a model of your process.

/** Decision variables and numbers (steps 5 and 6). */
data class AtmConfig(
    val atms: Int = 1,
    /** Mean time between two customers. */
    val timeBetweenCustomers: Duration = 10.minutes,
    val meanServiceTime: Duration = 6.minutes
)

/** Entity and process (steps 2 and 3): wait for a free ATM, use it for some time, and leave. */
class Customer(val atm: Resource, meanServiceTime: Duration) : Component() {
    val serviceTime = exponential(meanServiceTime)

    override fun process() = sequence {
        request(atm) {
            hold(serviceTime.sample())
        }
    }
}

/** The model. The same seed always gives the same result. */
class AtmQueue(val config: AtmConfig = AtmConfig(), val seed: Int = 42) : Environment(randomSeed = seed) {

    // Resources (step 4)
    val atm = Resource("atm", capacity = config.atms)

    val customers = ComponentGenerator(iat = exponential(config.timeBetweenCustomers), keepHistory = true) {
        Customer(atm, config.meanServiceTime)
    }

    /** Objective (step 7): how many minutes do customers wait on average? */
    val meanWait get() = atm.requesters.lengthOfStayStatistics.statistics().mean
}
