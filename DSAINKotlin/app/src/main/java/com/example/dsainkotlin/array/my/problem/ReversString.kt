package com.example.dsainkotlin.array.my.problem

/*
You are given a string s. You need to reverse the string.
Example 1:

Input:
s = Geeks
Output: skeeG
Example 2:

Input:
s = for
Output: rof
*/

class ReversString {
    fun reverse(str :String):String{
        var char =str.toCharArray()
//        var s=0
//        var e=char.size-1
//
//        while (s<e){
//            var temp =char[s]
//            char[s]=char[e]
//            char[e] =temp
//            s++
//            e--
//        }
//        return char.joinToString("")
        return buildString {
            for (i in char.size-1 downTo 0){
                append(char[i])
            }
        }
    }
}

fun main(){
    val newStr= ReversString().reverse("Geeks")
    println("New String With Reverse ----${newStr}")
}