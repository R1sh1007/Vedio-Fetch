package com.example.dsainkotlin.array.my.problem

class FloydsTringle {
    fun fpattern(){
        var k=4
        var count=1
        for (i in 0 until 4){
            for(j in 0 until i+1){
                print(count)
                count++
            }
            println(" ")
        }
    }
}

fun main(){
    var obj= FloydsTringle().fpattern()
    println(obj)
}