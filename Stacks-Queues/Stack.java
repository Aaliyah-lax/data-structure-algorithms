package W6_SackQueue;
/********************************************************
 *
 *  Project :  Project Using Stacks and Queues
 *  File    :  Stack.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.05.25
 *
 *  Description : 
 *
 *    1) Purpose of the code is to make a generic stack
 *    2) Data-structures used are Node linked lists
 *    3) Algorithms & techniques used are push (inserts new node at top of 
 *      linked list stack), pop (removes node from top of stack)
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented were push, pop, size, isEmpty and toString
 *
 *
 ********************************************************/
public class Stack<Item>
{
    private Node first;
    private int size;

    private class Node
    {
        Item data;
        Node next;
    }


/****************************************************

* Method : push
*
* Purpose : add item to top of stack
*
* Parameters : item - element to be push
*
* Returns : This method does not return a value.
*
****************************************************/
    public void push(Item data)
    {
        //add item to top of stack
        Node oldfirst = first;
        first = new Node();
        first.data = data;
        first.next = oldfirst;
        size++;
    }

/****************************************************

* Method : pop
*
* Purpose : remove and returns item at top of stack
*
* Parameters : none
*
* Returns : item at top of stack
*
****************************************************/
    public Item pop() //As we had in the lecture
    {
        //remove item from top of stack
        Item data = first.data;
        first = first.next;
        size--;
        return data;
    }

/****************************************************

* Method : size
*
* Purpose : returns number of items in stack
*
* Parameters : none
*
* Returns : number of items currently in stack
*
****************************************************/
    public int size() //Return the stack size.
    {
        return size;
    }

/****************************************************

* Method : isEmpty
*
* Purpose : checks if stack is empty
*
* Parameters : none
*
* Returns : true if no items in stack, otherwise false
*
****************************************************/
    public boolean isEmpty() //Checks if the stack is empty or not
    {
        return first == null; //from textbook
    }

/****************************************************

* Method : toString
*
* Purpose : returns a string value of stack content
*
* Parameters : none
*
* Returns : string value
*
****************************************************/
    public String toString() //As we had in the lecture 
    {
        String str ="";  //initialises output string
        for(Node currentNode=first; currentNode!=null; currentNode=currentNode.next)
        {
            str = str + currentNode.data + " "; //appends each node's data
        }
        return str;
    }
}
