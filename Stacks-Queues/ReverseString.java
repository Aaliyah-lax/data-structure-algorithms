package W6_SackQueue;
/********************************************************
 *
 *  Project :  Project Using Stacks and Queues
 *  File    :  ReverseString.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.05.25
 *
 *  Description : 
 *
 *    1) Purpose of the code is to reverse a string using a stack and a queue.
 *    2) Data-structures used are stacks (to reverse oder of the characters) and queues (to hold the characters)
 *    3) What algorithms, techniques, etc. are used in implementing the data structures.
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented were enqueue, dequeue, isEmpty, push and pop
 *
 *
 ********************************************************/
public class ReverseString 
{
    public static void main(String[] args) 
    {
        //define stack 
        Stack<Character> myStack = new Stack<>();
        //define queue
        Queue<Character> myQueue = new Queue<>();
    
        //declare string
        String inputStr = "string";

        //enqueue characters of string into myQueue
        for(int i=0; i<inputStr.length(); i++)
        {
            myQueue.enqueue(inputStr.charAt(i));
        }

        //if myQueue is not empty, dequeue an item from myQueue and push it back to myStack.
        while(!myQueue.isEmpty())
        {
            myStack.push(myQueue.dequeue());
        }

        //While myStack is not empty, pop an item from myStack and enqueue it to myQueue.
        while(!myStack.isEmpty())
        {
            myQueue.enqueue(myStack.pop());
        }

        //While myQueue is not empty, dequeue an item from myQueue and display it on the screen.
        while(!myQueue.isEmpty())
        {
            System.out.print(myQueue.dequeue());
        }

    }

}
