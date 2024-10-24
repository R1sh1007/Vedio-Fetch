package com.example.dsainkotlin.array.my.problem

class LongestSubString {
    fun findLogestSubString(str :String):Int{
        var set= mutableSetOf<Char>()
        var start=0
        var maxlength=0

        for(i in str.indices){
            if(set.contains(str[i])){
                set.remove(str[start++])
            }
//            while (set.contains(str[i])){
//                set.remove(str[start++])
//            }
            set.add(str[i])
            maxlength= maxOf(maxlength,i-start+1)
        }
        return maxlength
    }
}

fun main(){
    var obj= LongestSubString().findLogestSubString("abcabcbb")
    println(obj)
}