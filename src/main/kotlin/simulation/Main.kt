package simulation

import kotlin.time.DurationUnit

fun main() {
    val seeds = 1..100

    println("Mean wait per number of clerks, for ${seeds.count()} simulated days")
    for (clerks in 2..4) {
        val waits = seeds.map { simulate(DeskConfig(clerks = clerks), it).meanWait.toDouble(DurationUnit.MINUTES) }
        println("$clerks clerks: ${"%.1f".format(waits.average())} min")
    }
}
