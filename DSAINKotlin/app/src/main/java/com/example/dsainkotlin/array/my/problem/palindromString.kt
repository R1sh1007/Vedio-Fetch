package com.example.dsainkotlin.array.my.problem

/*Given a string S, check if it is palindrome or not.
Example 1:
Input: S = "abba"
Output: 1
Explanation: S is a palindrome
Example 2:

Input: S = "abc"
Output: 0
Explanation: S is not a palindrome
*/

class palindromString {

    fun checkPolindrom(str:String):Boolean{
        var char=str.toCharArray()
        var left =0
        var right=char.size-1
        while (left<right){
            if(char[left] != char[right]){
                return false
            }else{
                left++
                right--
            }
        }
        return true
    }
}

fun main(){
    var flag= palindromString().checkPolindrom("laal")
    if(flag){
        println(" String is Palindrome")
    }else{
        println(" String is not Palindrome")
    }
}