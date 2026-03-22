/********************************************************
 *
 *  Project :  Project Linked Lists pt.1
 *  File    :  LinkedListClient.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.02.25
 *
 *  Description : 
 *
 *    1) Tests the LinkedList methods to prepend, insert a new node after a key in a linked list,
 *       and remove a node after a key in a linked list.
 *    2) Data-structures used are linked lists.
 *    3) Algorithms & techniques used in implementing the data structures were 
 *       prependding to add node at begining off linked list, 
 *       insertAfter method used to insert a node after a key or prepend, 
 *       and removeAfter method used to remove/skip the next node after the key.
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented (optional): toString, add, insertAfter & removeAfter
 *
 *
 ********************************************************/
public class LinkedListClient {
    public static void main(String[] args) {
        LinkedList grades = new LinkedList();
        grades.add(100); // prepend
        grades.add(98); // prepend
        grades.add(87); // prepend
        grades.add(76); // prepend

        // uses insertAfter method
        grades.insertAfter(100, 99);
        grades.insertAfter(76, 32);
        grades.insertAfter(23, 89); // 23 is not in the list, so 89 will be added to the beginning of the list.
        System.out.println(grades);

        // removeAfter Implementation:
        // Please ensure that your code is handling edge cases like:
        // If you remove an element after the first node.
        // If you remove an element after a middle element.
        // If you attempt to remove the element after the last element, your code should not crash, as there is no such element.
        // If you implement the extra credit, please uncomment the following lines:

        grades.removeAfter(89); // remove the element after the first element
        System.out.println("Removing the element after the first element: " + grades);

        grades.removeAfter(87); // remove the element after a middle element
        System.out.println("Removing the element after a middle element: " + grades);

        grades.removeAfter(99); // remove the element after the last element. Your code should not crash.
        System.out.println("Removing the element after the last element: " + grades);

    }
}
