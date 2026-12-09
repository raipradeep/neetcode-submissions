class Solution {
    val nums = arrayOf(1, 2, 3, 3)
    var gvC = -0
    var repected=false

    fun hasDuplicate(nums: IntArray): Boolean {
        nums.forEachIndexed { index, value ->
            gvC = value 
            nums.forEachIndexed { index2, value2 ->
                    if (index != index2 && gvC == value2) {
                        repected=true
                    } 
                }
            } 
        return repected
    }
}