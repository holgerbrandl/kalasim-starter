package simulation

import org.kalasim.*
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes

// Placeholder model: customers arrive at a service desk and wait for a clerk.
// Replace it with the model described in REQUIREMENTS.md.

/** All assumptions of the model in one reviewable place. */
data class DeskConfig(
    val clerks: Int = 2,
    /** Mean time between two customers. */
    val interArrivalTime: Duration = 4.minutes,
    val meanServiceTime: Duration = 6.minutes,
    val openingHours: Duration = 8.hours
)

data class DeskResult(val arrived: Int, val waiting: Int, val inService: Int, val served: Int, val meanWait: Duration)

class ServiceDesk(val config: DeskConfig) : SimulationEntity("desk") {
    val clerks = Resource("clerks", capacity = config.clerks)
    val serviceTime = exponential(config.meanServiceTime)

    var arrived = 0
    var started = 0
    var served = 0
    var totalWait = Duration.ZERO

    /** The mean wait covers all customers whose service has started. */
    fun result() = DeskResult(
        arrived, waiting = arrived - started, inService = started - served, served,
        meanWait = if (started == 0) Duration.ZERO else totalWait / started
    )
}

class Customer(val desk: ServiceDesk) : Component() {
    override fun process() = sequence {
        val arrival = now
        desk.arrived++

        request(desk.clerks) {
            desk.started++
            desk.totalWait += now - arrival
            hold(desk.serviceTime())
        }
        desk.served++
    }
}

/** Simulate a single day. The same seed always gives the same result. */
fun simulate(config: DeskConfig = DeskConfig(), seed: Int = 1): DeskResult {
    lateinit var desk: ServiceDesk

    createSimulation(randomSeed = seed) {
        desk = ServiceDesk(config)
        ComponentGenerator(iat = exponential(config.interArrivalTime)) { Customer(desk) }
    }.run(config.openingHours)

    return desk.result()
}
