/********************************************************
 *
 *  Project :  Week 7 Lab - Binary Search Recursive
 *  File    :  BSRecursive.java
 *  Name    :  Aaliyah Laxmana
 *  Date    :  10.12.25
 *
 *  Description : 
 *
 *    1) Purpose of code : to implement a Binary Search using a recursive algorithm.
 *    2) Data structures used : array of integers
 *    3) Algorithms & techniques used : scanner for file input, recusrsive binary search
 *    4) Input files used: largeAllowlist.txt
 *    5) No output files are generating (optional).
 *    6) Methods implemented (optional) : main method and rankRecursive method
 *
 *  Changes :  <Description|date of modifications>
 *
 ********************************************************/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class BSRecursive 
{
    public static void main(String[] args) throws FileNotFoundException
    {
        // Open the file for reading.
        File file = new File("largeAllowlist.txt");
        Scanner inputFile = new Scanner(file);

        // sets first number in fikle as the array size (1 000 000)
        int arraySize = inputFile.nextInt();
        int[] whitelist = new int[arraySize];

        // Read all of the values from the file        
        for (int i = 0; i < arraySize; i++)
        {    
            // Reads a value from the file.
            whitelist[i] = inputFile.nextInt();
        }

        //open scanner and asks users for a key/number to look for
        Scanner sc = new Scanner(System.in);
        int key;
        System.out.println("Enter a key to look in whitelist: ");
        key = sc.nextInt();

        // sorts array for the binary search
        Arrays.sort(whitelist);

        // Read key, print if not in whitelist.
        //keyFound is -1 if key is not in whiltelist.
        //Displays the index of key is in whiltelist.
        int keyFound = rankRecursive(key, whitelist, 0, whitelist.length -1);
        
        if (keyFound != -1)
        {
            System.out.println("Recursive " + keyFound );
            System.out.println(key + " is at index " + keyFound );
        }    
        else
        {
            System.out.println(key + " is not in the list.");
        }
         
        // Close the file and scanner
        inputFile.close();
        sc.close();

    }

/****************************************************

* Method : rankRecursive
*
* Purpose : does a recursive binary search  to look for 
*           a given key in the int array
*           
* Parameters :  
    key - num looking for 
    a - array we check
    low - lowest index in array
    high - highest index in array

* Returns : returns index position of the key if found
*           otherwise returns -1 if key is not found
****************************************************/

    public static int rankRecursive(int key, int[] a, int low, int hi)
    {
        //Base case
        if (low>hi)
        {
            return -1;
        }
        // Define a variable as mid and set it as the mid point between low and hi
        int mid = low + (hi - low) / 2;

        // if key > a[mid] all the recursive method on the right part of mid 
        // and return the value from recursive method.
        if (key > a[mid])
        {
            return rankRecursive(key, a, mid + 1, hi); 
        }

        // If key  < a[mid] then call the recursive method on the low part of mid 
        //and return the value from recursive method.
        if (key < a[mid])
        {
            return rankRecursive(key, a, low, mid-1); 
        }

        // if none of the above apply, key is found at mid
        return mid;

    }
    
}
