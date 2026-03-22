/********************************************************
 *
 *  Project :  A Simple Compiler
 *  File    :  ResizingArrayStack.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  09.21.25
 *
 *  Description : 
 *
 *    1) Purpose of the code to make a generic stack that can be resized
 *    2) Data-structures used was  generic array Item[]
 *    3) Algorithms & techniques were thr resize method which is used
 *      in the push method to make array bigger and pop to make it smaller
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented (optional): isEmpty(), size(), 
 *                                       resize(), push() & pop().
 *
 *  Changes :  09.21.25
 *
 ********************************************************/

public class ResizingArrayStack<Item>
{
    private Item[] arr; //stack items
    private int size = 0; //number of items

/****************************************************

* Method : ResizingArrayStack
*
* Purpose : contructor initializes stack with capacity
*
* Parameters : capacity - initial size of array
*
* Returns : This method does not return a value.
*
****************************************************/
    public ResizingArrayStack(int capacity)
    {
        arr = (Item[])(new Object[capacity]); // cast array of Items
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
    public boolean isEmpty()
    {
        return size==0;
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
    public int size()
    {
        return size;
    }

/****************************************************

* Method : resize
*
* Purpose : resizes array to a new size
*
* Parameters : max - new size of array
*
* Returns : This method does not return a value.
*
****************************************************/
    public void resize(int max)
    {
        //move stack to a new array of size max
        Item[] temp = (Item[])(new Object[max]);
        for (int i=0; i<size; i++)
        {
            temp[i] = arr[i];
        }
        arr = temp; //arr reference points to new array temp
    }

/****************************************************

* Method : push
*
* Purpose : ass item to top of stack
*
* Parameters : item - element to be push
*
* Returns : This method does not return a value.
*
****************************************************/
    public void push(Item item)
    {
        //add item to top of stack
        if(size==arr.length) //checks if stack if full
        {
            //if it is full, doubles capacity and copies items to bigger array
            resize(2*arr.length); 
        }
        arr[size++]=item; //puts new item into next slot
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
    public Item pop()
    {
        //remove item from top of stack
        Item item = arr[--size]; //sets item as top element in array, and subtracts 1 from size
        arr[size] = null; //clears slot tht jus popped, avoids loitering
        if (size>0 && size==arr.length/4) // if stack is only 1/4 full, shrinks by half
        {
            resize(arr.length/2);
        }
        return item; //returnes popped value
    }

}
