package com.example.dsainkotlin.array.my.problem


/*Problem Statement:
A movie theatre owner wants to launch an App to book tickets and promote popular movies free of
cost for one or two days under the following conditions.
1. The user can register using his/her name & mobile number.
2. Total Free Seats are limited to 209 only.
3. Seats should be allotted in alphabetical order of the user’s first name, and a maximum of 5
tickets will be available for each starting alphabet. For example, a maximum of 5 tickets will
be available for names starting with A such as Ajay, Alok, Amit, Anmol and Aman. If the next
registration is from Abhay, it will be denied because Alphabet A has already consumed 5
tickets. Also, two seats can be reserved under one name, so, in that case, the number of free
tickets for the alphabet will be consumed, and names registered under that alphabet will be
less than 5.
Design a user interface where one can book free tickets by entering Name, Mobile Number, and
number of seats (maximum 2)*/
class MovieTheater {

//    val freeSeat =209
//    val maxTck=5
//
//    val startingAplhaBate:MutableMap<Char,Int> = mutableMapOf()

    fun CheckNae( name:String,mob:String,numSeatBook:Int) :String{
           var firstAlphabateOfNmae=name.first()
          val fixeSheet=209
          val maxAlphabaticalSeat=5
        val totalNoBookSeat=0
          val fistAlphabate =HashMap<Char,Int>()
        if((numSeatBook < 1) || (maxAlphabaticalSeat > 2) || numSeatBook > fixeSheet){
            return "Please Enter Valid Seat"
        }
        if(name.isEmpty()){
            return "Name can not be Null"
        }
        fistAlphabate.put(firstAlphabateOfNmae,numSeatBook)
        if(fistAlphabate.containsKey(firstAlphabateOfNmae)){
            if (fistAlphabate.getValue(firstAlphabateOfNmae) >5){
                return "$firstAlphabateOfNmae counsumed all free ticket"
            }
        }
        return ""
    }

}