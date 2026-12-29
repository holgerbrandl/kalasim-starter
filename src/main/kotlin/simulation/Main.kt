package simulation

import org.kalasim.enableComponentLogger
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.minutes

fun main() {
    println("What happens in the first 30 minutes?")
    AtmQueue().apply { enableComponentLogger() }.run(30.minutes)

    println("\nHow many ATMs do we need, so that customers wait for less than 5 minutes?")
    for (atms in 1..3) {
        val simulation = AtmQueue(AtmConfig(atms = atms))
        simulation.run(1000.days)
        println("$atms ATM(s): customers wait for %.1f minutes on average".format(simulation.meanWait))
    }
}
