package com.example.dsainkotlin.array.my.problem

class StringPermutation {

    fun getPermutationRecusive(str :String ,ans:String){
        if(str.isEmpty()){
            println(ans)
            return
        }
        for(i in str.indices){
            var charStr=str[i]
            var permutation=str.substring(0,i)+str.substring(i+1)
            getPermutationRecusive(permutation,ans+charStr)
        }
    }

    fun getUniquePermutation(s:String):List<String>{
        val chars=s.toCharArray().apply { sort() }
        val result = mutableListOf<String>()
        val used =BooleanArray(chars.size)

        fun backtrack(current:StringBuilder){
            if(current.length == chars.size){
                result.add(current.toString())
                return
            }
            for(i in chars.indices){
                if (used[i]||(i>0 && chars[i] == chars[i-1]&& !used[i-1])) continue
                used[i]=true
                current.append(chars[i])
                backtrack(current)
                current.setLength(current.length-1)
                used[i] =false
            }
        }
        backtrack(StringBuilder())
        return result
    }
}
fun main() {
    val input = "ABC"
    val permutations = StringPermutation().getPermutationRecusive(input,"")
    println(permutations)
   // println("Possible Number of Permution-----------${permutations.size}")


//    val inputWithDuplicates = "AAB"
//    val permutationsWithDuplicates = StringPermutation().getUniquePermutation(inputWithDuplicates)
//    println(permutationsWithDuplicates.joinToString(" "))
}