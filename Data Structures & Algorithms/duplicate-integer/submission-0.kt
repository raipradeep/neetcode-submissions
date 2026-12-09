class Solution {
    val nums = arrayOf(1, 2, 3, 3)

    //val nums = arrayOf(0, 1, 2, 3)
    val numsTwo = arrayOf(1, 2, 3, 4)
    var gvC = -0
    var repected=false

    fun hasDuplicate(nums: IntArray): Boolean {
        nums.forEachIndexed { index, value ->
            gvC = value //1
            nums.forEachIndexed { index2, value2 ->
                    if (index != index2 && gvC == value2) {
                        repected=true
                    } 
                }
            } 
        return repected
    }
}