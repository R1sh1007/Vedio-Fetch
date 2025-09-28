package com.example.dsainkotlin.array.optemizeInAlgoVisual

/**
 * Created by Rishi Porwal
 */
class Problem {

//    if empty, do nothing
//
//    s = 0, e = lenFilled - 1
//
//    while (s < e):
//
//    if (A[s] + A[e] === v): return (s, e)
//
//    elif (A[s] + A[e] < v): s++
//
//    else: e--
//
//    return (null, null)

    fun sortedArray(){
        var arr = intArrayOf(10, 2, 14, 7, 1, 15)

        do {
            var swap =false
            for (i in 1 until arr.size-1){
                if(arr[i]< arr[i-1]){
                    arr[i]=arr[i-1].also { arr[i-1] = arr[i] }
                    swap=true
                }
            }

        }while (swap)
        println(arr.joinToString())
    }
}

fun main(){
    var obj= Problem()
  //  obj.twoSum()
    obj.sortedArray()

}