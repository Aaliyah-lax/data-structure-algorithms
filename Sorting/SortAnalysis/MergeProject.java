import W6_SackQueue.Queue;

/********************************************************
 *
 *  Project :  Week 9 - Project Merge Sort using Queues
 *  File    :  MergeProject.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.26.25
 *
 *  Description : 
 *
 *    1) Purpose of code is to implement merge method in two sorted queues.
 *    2) Data structures used are the auqilary queue of type Queue<Integer>.
 *    3) Algorithms & techniques used were merge sort and queues.
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented: merge(), less(), show(), and main().
 *
 ********************************************************/
public class MergeProject
{

/****************************************************

* Method : merge
*
* Purpose : The merge method merges two sorted queues 
* into one combined sorted queue with the auxQueue 
* to temporarily store contents of queue
*
* Parameters : queueA - a Queue<Integer> that's sorted
* queueB - a Queue<Integer> that's sorted
*
* Returns : queueA, a Queue<Integer> with both queues together 
* and sorted in ascending order
*
****************************************************/

    private static Queue merge(Queue<Integer> queueA, Queue<Integer> queueB)
    {

        /* To Do: Write your code here. */

        Queue<Integer> auxQueue = new Queue();

        int sizeA = queueA.size();
        int sizeB = queueB.size();

        for (int i=0 ; i<sizeA ; i++)
        {
            auxQueue.enqueue(queueA.dequeue());
        }

        for (int i=0 ; i<sizeA+sizeB ; i++)
        {
            if (auxQueue.isEmpty())
            {
                queueA.enqueue(queueB.dequeue());
            }
            else if(queueB.isEmpty())
            {
                queueA.enqueue(auxQueue.dequeue());
            }
            else if (less(auxQueue.peek(), queueB.peek()))
            {
                queueA.enqueue(auxQueue.dequeue());
            }
            else
            {
                queueA.enqueue(queueB.dequeue());
            }
        }

        return queueA;

    }

    /**
     * *************************************************************************
     * Helper sorting function.
     * *************************************************************************
     */
    // is v < w ?
    private static boolean less(Comparable v, Comparable w)
    {
        return v.compareTo(w) < 0;
    }

    // print array to standard output
    private static void show(Queue a)
    {
        System.out.println(a);
    }
/****************************************************

* Method : main
*
* Purpose : The main method tests the merge() method
*
* Parameters : args
*
* Returns : This method does not return a value.
*
****************************************************/
    public static void main(String[] args)
    {
        Queue<Integer> num1List = new Queue<>();
        Queue<Integer> num2List = new Queue<>();
        Queue<Integer> num3List = new Queue<>();
        num1List.enqueue(12);
        num1List.enqueue(26);
        num1List.enqueue(35);
        num1List.enqueue(42);
        System.out.println("First Sorted Queue: " + num1List);

        num2List.enqueue(10);
        num2List.enqueue(27);
        num2List.enqueue(55);
        num2List.enqueue(57);
        System.out.println("Second Sorted Queue: " + num2List);
        
        num3List = merge(num1List, num2List);
        System.out.print("Merged Two Sorted Queues: ");
        show(num3List);
    }
}
