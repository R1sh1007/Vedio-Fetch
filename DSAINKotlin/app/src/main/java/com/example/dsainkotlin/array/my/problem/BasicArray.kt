package com.example.dsainkotlin.array.my.problem

class BasicArray {
    val a= intArrayOf(23,43,12,23,65,5,23,34,12,43,12,56,23,12)
    val ar = intArrayOf(1, 2, 3, 4, 5, 5)

    fun sumOfElement(){
        var sum=0
        var count=0
        for (i in ar.indices){
            sum +=ar[i]
            count++
        }
        println("sum of all element ${sum}")
        println("aveage  of all sum element ${sum/count}")


    }

    fun rearrangeArrayIncresingAndDecresingOrder(){

        for (i in ar.indices)
            for (j in 0 until ar.size-i-1){
                if(ar[j]>ar[j+1]){
                    swap(ar,j,j+1)
                }
            }
        var start=ar.size/2
        var end=ar.size-1
        while (start<end){
            swap(ar,start,end)
            start++
            end--
        }
        println("Rearrange the array incresing and Decresing Order... Element is ${ar.joinToString()}")


    }

    fun swap(a:IntArray,i:Int,j:Int){
        var temp =a[j]
        a[j] =a[i]
        a[i]=temp
    }


    fun countOfFrequency(){
        var map=HashMap<Int,Int>()
        for(i in 0 until a.size-1){
            if(map.containsKey(a[i])){
                map[a[i]]=map[a[i]]!!+1
            }else{
                map[a[i]]=1
            }
        }
        println(" Element  ${map.entries.joinToString {  "key is ${it.key}....value ocuure is ${it.value}" }}")
    }

    fun reverseArray(){
        var start=0
        var end=a.size-1
        while (start<end)
        {
            var temp=a[end]
            a[end]=a[start]
            a[start]=temp
            start++
            end--
        }
        println("Reverse Element Element is ${a.joinToString()}")
    }

    fun largeElm(){
        var max=a[0]
        for (i in a.indices){
            if(max<a[i]){
                max=a[i]
            }
        }
        println("largest Element is ${max}")
    }

    fun smallestNum(){
        var smin=a[0]
        for(i in a.indices){
            if(a[i]<smin){
                smin=a[i]
            }
        }
        println("smallest Element is ${smin}")

    }

    fun secondLargeElement(){
        var max=Int.MIN_VALUE
        var smax=Int.MIN_VALUE
        for(i in a.indices){
            if(a[i]>max){
                smax=max
                max=a[i]
            }
            else if(smax < a[i] && max!=a[i]){
                smax=a[i]
            }
        }
        println(" Second largest Element is ${smax}")

    }
}

fun main(){
    val larg= BasicArray()
    larg.sumOfElement()
}