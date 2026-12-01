import util.productOf

fun day01a(input: List<String>) =
    jiri(input, reverseOrder())

fun day01b(input: List<String>) =
    jiri(input, naturalOrder())

fun jiri(input: List<String>, sortComparator: Comparator<Int>) =
    input.map { it.toInt() }
        .groupBy { it }
        .map { (nr, group) -> nr to group.size }
        .sortedWith(compareBy(sortComparator) { (_, groupSize) -> groupSize })
        .take(3)
        .productOf { (nr, _) -> nr }

