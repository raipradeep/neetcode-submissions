class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val seen = HashSet<Int>()
        for(n in nums){
            if(seen.contains(n)){
                return true
            }
            seen.add(n)
        }
        return false
    }
}