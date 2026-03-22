/********************************************************
 *
 *  Project :  Project Linked Lists
 *  File    :  LinkedList.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.02.25
 *
 *  Description : 
 *
 *    1) Purpose of this code is to make a linked list class that stores integer values.
 *    2) Data structures used are linked lists.
 *    3) Algorithms and techniques used: traversal for search and toString methods
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented: add, search, toString, removeFirst, insertAfter, & removeAfter
 * 
 * Changes :  <10.02.25>
 * 
 *
 ********************************************************/

public class LinkedList 
{
    //private instance fields
    private Node first; // points to the first node


    private class Node
    {
        private Node next; // reference to the next node
        private int data; // value stored in the node
    }

    //methods
/****************************************************

* Method : add
*
* Purpose : Adds a new node to the front of the linked list 
*           with the given integer value
*
* Parameters : data - integer value to add
*
* Returns : This method does not return a value.
*
****************************************************/
    public void add(int data)
    {
        Node oldFirst = first;      // saves current first/old node
        first = new Node();         // creates a new node
        first.data = data;          // assigns data to new/first node
        first.next = oldFirst;      // links new node to previous first node

        Node currentNode = first;      // saves current first/old node
        first = new Node();         // creates a new node
        first.data = data;          // assigns data to new/first node
        first.next = currentNode;      // links new node to previous first node
    }

/****************************************************

* Method : search
*
* Purpose : Searches linked list for node with given key value
*
* Parameters : key - integer value to search for
*
* Returns : returns true if key is found, and false if not found
*
****************************************************/
    public boolean search(int key)
    {
        // starts with first node (head of list)
        Node currentNode = first;

        // tracks if we found key
        boolean found = false;

        // loops until we reach the end OR found the key
        while(currentNode != null && !found)
        {
            // checks if current node's data matches key
            if(currentNode.data == key)
            {
                found = true;
            }
            // moves to next node in list
            currentNode = currentNode.next;
        }
        // returns true if found, false if not found
        return found;
    }

/****************************************************

* Method : toString
*
* Purpose : Creates string of values in linked list
*
* Parameters : none
*
* Returns : returns String str containing all the node values
*
****************************************************/
    public String toString()
    {
        String str ="";  //initialises output string
        for(Node currentNode=first; currentNode!=null; currentNode=currentNode.next)
        {
            str = str + currentNode.data + " "; //appends each node's data
        }
        return str;
    }

/****************************************************

* Method : removeFirst
*
* Purpose : Removes the first node from the linked list and does
*           nothing if the list is empty
*
* Parameters : none
*
* Returns : This method does not return a value.
*
****************************************************/
    public void removeFirst()
    {
        // checks if list is not empty
        if(first != null)       
        {
            first = first.next; // updates first to next node
        }
    }

    // added for another assignment
/****************************************************

* Method : insertAfter
*
* Purpose : Inserts a new node right after key in the linked list,
*           if key is not found  in the list, add(prepend) it to the list.
*
* Parameters : key - integer value to search for
*             item - integer value to insert
*
* Returns : This method does not return a value.
*
****************************************************/
    public void insertAfter(int key, int item)
    {
        //Create a node named newNode with the newItem
        //then insert the NewNode right after
        //the node that contains key

         /* Type your code here. */

         // starts with first node (head of list)
         Node currentNode = first;
         while (currentNode != null)
         {
            if (currentNode.data==key) // if key is found
            {
                Node newNode = new Node();
                newNode.data = item; // puts item in a new node
                newNode.next = currentNode.next;
                currentNode.next = newNode; // adds/inserts new node in linked list
                return; // stops method
            }
            currentNode = currentNode.next; // moves to next node 
         }

         //If the key is not in the list add(prepend) the newItem
         //note prepend is add at begining of list
              
        /* Type your code here. */ 
        add(item);
    }

    /****************************************************

* Method : removeAfter
*
* Purpose : Removes the node that comes after key in the linked list,
*           if the key is not on the list do nothing.
*
* Parameters : key - integer value to search for
*
* Returns : This method does not return a value.
*
****************************************************/
    public void removeAfter(int key)
    {
        Node currentNode = first;
         while (currentNode != null)
         {
            if (currentNode.data==key) // if key is found
            {
                if (currentNode.next != null) // checks if there is a node after key
                {
                    currentNode.next =currentNode.next.next; // removes/skips over node coming after the key
                    return; // stops method
                }
            }
            currentNode = currentNode.next; // moves to next node 
         }
    }

}
