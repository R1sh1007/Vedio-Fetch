package com.example.myapplication.sorting.question


class WordOccurence {
    fun wordOcurr() {
        val str = "GeeksForGeeks"
        val char = str.toCharArray()
        val hm = HashMap<Char, Int>()
        for (ch in char) {
            if(hm.containsKey(ch)){
                hm.put(ch, hm.getOrDefault(ch, 0) + 1)
            }else{
                hm.put(ch, 1)
            }
        }
        hm.forEach{key,value->
            println("word --${key}---Occur Times ${value}")
        }
    }
}
