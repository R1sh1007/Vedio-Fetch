package com.example.dsainkotlin.array.my.problem

class MagicalNumber {

    fun magicalNum(n:Int):Int{
var magicCount=0
        for (i in 1..n){
            val binaryString = Integer.toBinaryString(i)
            var sum = 0
            for(ch in binaryString){
                if(ch=='0'){
                   sum+=1
                }else if(ch=='1'){
                    sum+=2
                }
            }
            if(sum % 2 !=0){
                magicCount++
            }
        }
    return magicCount
    }
}

fun main(){
    var obj= MagicalNumber().magicalNum(5)
    println(obj)
}