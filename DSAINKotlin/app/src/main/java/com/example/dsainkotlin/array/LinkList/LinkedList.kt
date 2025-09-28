package com.example.dsainkotlin.array.LinkList

/**
 * Created by Rishi Porwal
 */
data class Node(var data:Int, var next: Node?=null)

class LinkedList {
    //head->null
    // (2,next)->null
    private var head: Node?=null


    fun add(value: Int){
        var newNode= Node(value)
        if (head == null){
            head =newNode
            return
        }else{
            var temp =head
            while (temp?.next !=null){
                temp=temp?.next
            }
            temp?.next=newNode
        }
    }

    fun delete(value:Int){
       if(head==null){
           return
       }
       if(head?.data == value){
            head=head?.next
        }
       var temp =head
        while (temp?.next !=null){
            if(temp?.next?.data ==value){
                temp.next=temp.next?.next
                return
            }
            temp=temp?.next
        }
    }

    fun update(oldValue:Int,newValue:Int){
        if(head==null){
            return
        }
        if(head?.data == oldValue){
            head?.data =newValue
        }

        var temp = head
        while (temp?.next !=null ){
            if(temp?.next?.data !=oldValue){
                temp=temp.next
            }else{
                temp?.next?.data=newValue
            }
        }
    }

    // search Items
    fun getItemIndex(value:Int):Int{
        if(head == null){
            println("In Linklist Data Not Found")
            return -1
        }
        var indexValue=0

        if(head?.data ==value){
            return indexValue
        }
        var temp =head
        while (temp?.next != null){
            if(temp?.data == value){
                return indexValue
            }else{
                indexValue++
                temp=temp.next
            }
        }
        return -1
    }

    fun reverse(){
        var previouse: Node?=null
        var current=head
        var next: Node?

        while (current !=null){
            next =current?.next
            current.next=previouse
            previouse=current
            current=next
        }
        head =previouse
    }


    fun printlist(){
        var temp=head
        while (temp !=null){
            print("${temp.data} -> ")
            temp=temp.next
        }
        println("null")
    }

}
fun main(){
    var list= LinkedList()
    list.add(10)
    list.add(20)
    list.add(30)
    list.add(40)
    list.add(50)

    //list.update(50,5)
    //list.delete(30)
    // list.reverse()
    //list.printlist()


    println(list.getItemIndex(30))


}