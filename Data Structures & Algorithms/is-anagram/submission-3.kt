class Solution {
    val s = "xx"
    val t = "x"
    fun isAnagram(s: String, t: String): Boolean {
        if (s.length != t.length) return false
        val temp = t.toMutableList()
        s.forEach {
            if(temp.contains(it)){
                temp.remove(it)
            }else{
                return false
            }
        }
        return temp.isEmpty()
    }
}