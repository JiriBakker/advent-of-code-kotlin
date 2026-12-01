import util.productOf

fun day01a(input: List<String>) =
    computeOccurenceProduct(input, reverseOrder())

fun day01b(input: List<String>) =
    computeOccurenceProduct(input, naturalOrder())

fun computeOccurenceProduct(input: List<String>, sortComparator: Comparator<Int>) =
    input.map(String::toInt)
        .groupBy { it }
        .map { (nr, group) -> nr to group.size }
        .sortedWith(compareBy(sortComparator) { (_, groupSize) -> groupSize })
        .take(3)
        .productOf { (nr, _) -> nr }

