package com.example.dsainkotlin.array.my.problem
/*Given the function accepts an integer arr of size n as its argument. The function needs to return the index of equiibrium point int ht array, where the sum of elements on the left of the index is equal to the sum of elements on the right of the index. If no equilibrium point exists, the function should return -1.

Input arr: {3,4,3,1,6}
Output: 2

Explanation: 3+4 = 7 and 1+6 = 7 so 3 is the equilibrium point having index 2.
*/
class EquilibriumSum {

    fun equibriumSumFind() :Int{
        var arr= arrayOf(3,4,3,1,6)
        var totalSum=arr.sum()
        var leftSum=0
        var rightSum=0

        for(i in arr.indices){
            rightSum =totalSum -arr[i]-leftSum
            if(leftSum==rightSum){
                return i
            }
            leftSum +=arr[i]
        }
        return -1
    }
}
fun main(){
    var obj = EquilibriumSum().equibriumSumFind()
    println(obj)
}