package com.example.myapplication.sorting

class MissingNumInArray {

//    var arr:IntArray =intArrayOf(1,2,4,5,7,8,9,10,12,14,16,17,19,20)
//    //println("Hello, world!!!")
//    var stringNum= missingNumber(arr)
//    println(stringNum)

    fun missingNumber(arr:IntArray):String{
        var expectedNum=arr.first()
        var str= StringBuffer()
        var arrayIndex=0
        while(expectedNum <= arr.last()){
            if(arrayIndex<arr.size && arr[arrayIndex] == expectedNum){
                arrayIndex++
            }else{
                str.append(expectedNum).append(" ")
            }
            expectedNum++
        }

        return str.toString()

    }
}