package com.example.dsainkotlin.array.my.problem
/*A carry is a digit that is transferred to left if sum of digits exceeds 9 while adding two numbers from right-to-left one digit at a time

You are required to implement the following function.

Int NumberOfCarries(int num1 , int num2);

The functions accepts two numbers ‘num1’ and ‘num2’ as its arguments. You are required to calculate and return  the total number of carries generated while adding digits of two numbers ‘num1’ and ‘ num2’.

Assumption: num1, num2>=0

Example:

Input
Num 1: 451
Num 2: 349
Output
2
Explanation:

Adding ‘num 1’ and ‘num 2’ right-to-left results in 2 carries since ( 1+9) is 10. 1 is carried and (5+4=1) is 10, again 1 is carried. Hence 2 is returned.

Sample Input

Num 1: 23

Num 2: 563

Sample Output

0 in kotlin simple way

Approch
For num1 = 451 and num2 = 349:

Add the last digits: 1 + 9 = 10 → carry is generated.
Add the next digits with carry: 5 + 4 + 1 = 10 → carry is generated.
Add the next digits: 4 + 3 + 0 = 7 → no carry.
Total carries = 2.
For num1 = 23 and num2 = 563:

Add the last digits: 3 + 3 = 6 → no carry.
Add the next digits: 2 + 6 = 8 → no carry.
Since there are no more digits in num1, only 5 remains, but no carry is needed.
Total carries = 0.

*/
class CarriesNumer {

    fun carriesCount(num:Int,num2:Int):Int{
        var n1=num
        var n2=num2
        var carry =0
        var totalcarries=0
        var sum :Int
        while (n1>0 || n2>0){
            sum =(n1%10)+(n2%10)+carry
            if(sum >9){
                carry=1
                totalcarries++
            }else{
                carry=0
            }
            n1/=10
            n2/=10
        }
        return totalcarries
    }
}

fun main(){
    var obj= CarriesNumer().carriesCount(451,349)
    println(obj)
}