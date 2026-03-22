/********************************************************
 *
 *  Project :  Project Linked Lists pt.2
 *  File    :  ListNoDuplicate.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.02.25
 *
 *  Description : 
 *
 *    1) Purpose of this code is to test removeDuplicate method class LinkedListPt2,
 *       which removes a duplicate value in the list and prepends the new number in front 
 *       of the list, and if there us no duplication it prepends the dumber to the list.
 *    2) Data structures used are linked lists.
 *    3) Algorithms and techniques used: traversal for removeDuplicate & toString methods
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented: toString & removeDuplicate
 * 
 * Changes :  <10.02.25>
 * 
 *
 ********************************************************/
public class ListNoDuplicate 
{
    public static void main(String[] args) 
    {
        //create linked list from example 
        LinkedListPt2 a = new LinkedListPt2();
        a.removeDuplicate(12);
        a.removeDuplicate(13);
        a.removeDuplicate(14);
        a.removeDuplicate(12);// to check if the duplicated node is the last node
        a.removeDuplicate(12); // to check if the duplicated node is the first node
        a.removeDuplicate(14); // to check if the duplicated node is one ofthe middle nodes
        System.out.println(a);

        //test from instructions
        //create linked list for the test
        LinkedListPt2 test = new LinkedListPt2();
        // adds items to linked list
        test.add(9);
        test.add(10);
        test.add(11);
        test.add(12);
        test.add(13); // list should be 13 12 11 10 9
        test.removeDuplicate(10); //removes duplicate 10 from list and prepends
        System.out.println(test); // list prints 10 12 12 11 9
    }

}
