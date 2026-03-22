import Queue;
import Queue.Node;

package W6_SackQueue;
/********************************************************
 *
 *  Project :  Project Using Stacks and Queues
 *  File    :  Queue.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.05.25
 *
 *  Description : 
 *
 *    1) Purpose of the code is to make a generic queue
 *    2) Data-structures used are Node linked lists
 *    3) Algorithms & techniques used are enqueue (to adds new nodes at the end of the linked list)
 *       and dequeue (to remove nodes from the front of the queue.)
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented were enqueue, dequeue, size, isEmpty & toString
 *
 *
 ********************************************************/
public class Queue<Item>
{
    private Node first;
    private Node last;
    private int size;
    
    private class Node
    {
        Item data;
        Node next;
    }

/****************************************************

* Method : Sort
*
* Purpose : adds an element to end of queue
*
* Parameters : data - element added to the queue
*
* Returns : This method does not return a value.
*
****************************************************/

    public void enqueue(Item data)
    {
        // add item to end of the list
        Node oldlast = last;
        last = new Node();
        last.data = data;
        last.next = null;
        if (isEmpty()) 
        {
            first = last;
        }
        else
        {
            oldlast.next = last;
        }
        size++;
    }

/****************************************************

* Method : Sort
*
* Purpose : removes and returns element at front of queue
*
* Parameters :none
*
* Returns : returns value removed from front of list
*
****************************************************/

    public Item dequeue() //As we had in the lecture
    {
        // remove item from beginning of the list
        Item data = first.data;
        first = first.next;
        if(isEmpty())
        {
            last = null;
        }
        size--;
        return data;

    }

/****************************************************

* Method : size
*
* Purpose : returns number of items in queue
*
* Parameters : none
*
* Returns : number of items currently in queue
*
****************************************************/

    public int size() //Return the stack size.
    {
        return size;
    }

/****************************************************

* Method : isEmpty
*
* Purpose : checks if queue is empty
*
* Parameters : none
*
* Returns : true if no items in queue, otherwise false
*
****************************************************/
    public boolean isEmpty() //Checks if the stack is empty or not
    {
        return first == null;

    }

/****************************************************

* Method : toString
*
* Purpose : returns a string value of queue content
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
    
