import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.set
import kotlin.text.iterator

private const val waypoints = "roygbv"

fun distanceBetween(pos1: Int, pos2: Int) =
    if (pos1 == pos2) {
        // If same position, count as full roundtrip
        waypoints.length
    } else {
        ((pos2 - pos1) + waypoints.length) % waypoints.length
    }

fun determineDistance(input: String, getNextPosFunc: (Char, Int) -> Int): Int {
    var curPos = 0
    var distance = 0

    for (instruction in input) {
        val nextPos = getNextPosFunc(instruction, curPos)
        distance += distanceBetween(curPos, nextPos)
        curPos = nextPos
    }

    return distance
}

fun day02a(input: String): Int {
    return determineDistance(input) { instruction, _ ->
        waypoints.indexOf(instruction)
    }
}

fun day02b(input: String): Int {
    val instructionCounts =
        input
            .groupBy { it }
            .entries
            .associate { (instruction, group) -> instruction to group.size }
            .toMutableMap()

    return determineDistance(input) { _, curPos ->
        var nextPos = curPos

        // Find first waypoint that still has instructions available (moving left through waypoints, starting at current waypoint)
        while (instructionCounts.getOrDefault(waypoints[nextPos], 0) == 0) {
            nextPos = (nextPos - 1).mod(waypoints.length)
        }

        // Mark instruction as used (once)
        instructionCounts[waypoints[nextPos]] = instructionCounts[waypoints[nextPos]]!! - 1

        nextPos
    }
}