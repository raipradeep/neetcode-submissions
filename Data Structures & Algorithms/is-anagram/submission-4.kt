class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if(s.length != t.length) return false
        val shortedS= s.toList().sorted()
        val shortedT= t.toList().sorted()
        return shortedS==shortedT
    }
}