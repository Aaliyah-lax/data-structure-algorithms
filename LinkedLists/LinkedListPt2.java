/********************************************************
 *
 *  Project :  Project Linked Lists pt.2
 *  File    :  LinkedListPt2.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.02.25
 *
 *  Description : 
 *
 *    1) Purpose of this code is to make a linked list class that stores integer values. 
 *       Also haa a removeDuplicate method that removes a duplicate value in the list and 
 *       prepends the new number in front of the list, and if there us no duplication it 
 *       prepends the dumber to the list.
 *    2) Data structures used are linked lists.
 *    3) Algorithms and techniques used: traversal for removeDuplicate & toString methods
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented: add, toString & removeDuplicate
 * 
 * Changes :  <10.02.25>
 * 
 *
 ********************************************************/

public class LinkedListPt2 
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

* Method : removeDuplicate
*
* Purpose : Removes the first node from the linked list and does
*           nothing if the list is empty
*
* Parameters : none
*
* Returns : This method does not return a value.
*
****************************************************/
    public void removeDuplicate(int data)
    {
        // prepend to list
        add(data);

        Node preNode = first; // item just added
        Node currentNode = first.next; // item after first/prev node
        boolean flag = true; //stops loop when duplicate is removed

        // starts with node after first, runs while currentNode is not null and flag is true, moves to next node
        for (currentNode = preNode.next; currentNode != null && flag; currentNode = currentNode.next)
        {
            if(currentNode.data == data)
            {
                // if there is a duplicate, removes the duplicate
                preNode.next = currentNode.next;
                // stops loop
                flag = false;
            }
            else
            {
                //if theres no duplicate, prepend number to start of list
                preNode = currentNode; // moves preNode pointer forward, pointing at currentNode
               
            }

        }

    }

}
