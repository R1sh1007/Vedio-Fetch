package com.example.dsainkotlin.array.my.problem

import java.util.Arrays

/*
* Given two strings a and b consisting of lowercase characters. The task is to check whether two given strings are an anagram of each other or not. An anagram of a string is another string that contains the same characters, only the order of characters can be different. For example, act and tac are an anagram of each other. Strings a and b can only contain lower case alphabets.

Note:-

If the strings are anagrams you have to return True or else return False

|s| represents the length of string s.


Example 1:

Input:a = geeksforgeeks, b = forgeeksgeeks
Output: YES
Explanation: Both the string have same characters with
        same frequency. So, both are anagrams.
        */

class AnagramString {
    fun checkAnagram(str1:String,str2:String):String{
        if(str1.length !=str2.length){
            return "both String is not same String "
        }else{
            val char1=str1.lowercase().toCharArray().apply {sort()}
            val char2=str2.lowercase().toCharArray().apply {sort()}
            if (Arrays.equals(char1,char2)){
                return "both String is same String "
            }
       //     val sortString1=String(char1)
         //   val sortString2=String(char2)
//            if (sortString1.equals(sortString2)){
//                return "both String is same String "
//            }
        }
        return ""
    }
}

fun main(){
    println("${AnagramString().checkAnagram("geeksforgeeks","forgeeksgeeks")}")
}