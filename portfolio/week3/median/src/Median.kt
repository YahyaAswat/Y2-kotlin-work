// Task 7.7.1: statistics functions

fun median(list: List<Float>): Float{

    val listSize = list.size
    if (listSize == 0)
    {
        throw IllegalArgumentException("List should not be empty")
    }
    var sortedList = list.toMutableList()
    sortedList.sort()
    if (listSize % 2 == 0)
    {
        // Even Implementation
        val minusOne = sortedList[(listSize/2)-1]
        val plusOne = sortedList[(listSize/2)]
        return (minusOne + plusOne)/2
    }
    else
    {
        // Odd Implementation
        return sortedList[(listSize-1)/2]
    }

}