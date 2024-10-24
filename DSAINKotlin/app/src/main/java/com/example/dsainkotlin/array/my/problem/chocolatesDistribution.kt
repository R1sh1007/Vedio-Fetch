package com.example.dsainkotlin.array.my.problem

/*Given an array of N integers where each value represents the number of chocolates in a packet. Each packet can have a variable number of chocolates. There are m students, the task is to distribute chocolate packets such that:

Each student gets one packet.
The difference between the number of chocolates in the packet with maximum chocolates and the packet with minimum chocolates given to the students is minimum.
Examples:

Input : arr[] = {7, 3, 2, 4, 9, 12, 56} , m = 3
Output: Minimum Difference is 2
Explanation:
We have seven packets of chocolates and we need to pick three packets for 3 students
If we pick 2, 3 and 4, we get the minimum difference between maximum and minimum packet sizes.

Input : arr[] = {3, 4, 1, 9, 56, 7, 9, 12} , m = 5
Output: Minimum Difference is 6

Input : arr[] = {12, 4, 7, 9, 2, 23, 25, 41, 30, 40, 28, 42, 30, 44, 48, 43, 50} , m = 7
Output: Minimum Difference is 10  in kotlin

Approach:
Sort the array of packets. Sorting helps to easily pick consecutive packets, minimizing the difference between the maximum and minimum chocolates.
After sorting, the minimum difference will be found by considering every subarray of size m and checking the difference between the largest and smallest chocolates in that subarray.
Return the minimum difference found.

Array: {7, 3, 2, 4, 9, 12, 56}, Students: 3
Sorted Array: {2, 3, 4, 7, 9, 12, 56}
We check subarrays of size 3:
Subarray {2, 3, 4}: Difference = 4 - 2 = 2
Subarray {3, 4, 7}: Difference = 7 - 3 = 4
Subarray {4, 7, 9}: Difference = 9 - 4 = 5
Subarray {7, 9, 12}: Difference = 12 - 7 = 5
Subarray {9, 12, 56}: Difference = 56 - 9 = 47
The minimum difference is 2.

*/
class chocolatesDistribution {

    fun findMin() :Int{
        var chocoletArr= arrayOf(7, 3, 2, 4, 9, 12, 56).apply { sort() }
        val student =3
        var minChoco=Int.MAX_VALUE

        for(i in 0 until chocoletArr.size-3){
            val diff=chocoletArr[i+student-1]-chocoletArr[i]
            if(diff <=minChoco){
                minChoco=diff
            }
        }
        return minChoco
    }
}

fun main(){
    var obj = chocolatesDistribution().findMin()
    println(obj)
}