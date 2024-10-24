package com.example.dsainkotlin.array.my.problem


/*Given an expression string x. Examine whether the pairs and the orders of {,},(,),[,] are correct in exp.
For example, the function should return 'true' for exp = [()]{}{[()()]()} and 'false' for exp = [(]).

Note: The driver code prints "balanced" if function return true, otherwise it prints "not balanced".

Examples :

Input: {([])}
Output: true
Explanation: { ( [ ] ) }. Same colored brackets can form balanced pairs, with 0 number of unbalanced bracket.

Input: ([]
Output: false
Explanation: ([]. Here square bracket is balanced but the small bracket is not balanced and Hence , the output will be unbalanced.

*/


class ParenthesesBlance {

    fun isBalance(str : String):Boolean{
        val stack=ArrayDeque<Char>()
        for(ch in str){
            when(ch){
                '{','(','[' -> stack.addLast(ch)
                '}',')',']' -> {
                    if (stack.isEmpty()) {
                        return false
                    }
                    val last = stack.removeLast()
                    if(!mismatchPair(last,ch))
                        return false
                }
            }
        }
        return stack.isEmpty()
    }

    private fun mismatchPair(open: Char, closing: Char): Boolean {
     return (open == '(' && closing ==')') ||(open == '{' && closing =='}')||(open == '[' && closing ==']')
    }

}

fun main(){
    val testCases = "[()]"
    val obj= ParenthesesBlance()
    val result = if (obj.isBalance(testCases)) "Balanced" else "not Balance"
    println("Expression ${result} is Result")
}