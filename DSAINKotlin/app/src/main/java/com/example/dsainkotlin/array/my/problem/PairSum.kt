package com.example.dsainkotlin.array.my.problem

fun main(){
    val arr = intArrayOf( 5, 7, 3, 4, 6, 8, 2)
        //val pairResult=PairOfSumInArray()
    if (pairSum(arr,9).isEmpty()){
        println("No pair found")
    }else{
        println("pair of sum......${pairSum(arr,9)}")
    }
}

fun pairSum(a :IntArray,target:Int):List<Pair<Int,Int>>{
    var result = mutableListOf<Pair<Int,Int>>()
    var set=HashSet<Int>()
    for(i in a){
        var diff=target-i
        if(diff in set){
            result.add(Pair(i,diff))
        }else{
            set.add(i)
        }
    }
    return result
}