/********************************************************
 *
 *  Project :  Week 8 - Project Sorting Cars
 *  File    :  CarsDemo.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.20.25
 *
 *  Description : 
 *
 *    1) Purpose of the code is to sort Car objects with insertion, selection and shell sort.
 *    2) Data-structures are used: Array of Car objects.
 *    3) Algorithms were insertion, selection and shell sort.
 *    4) Input files: Cars1K.csv, Cars10K.csv, Cars20K.csv, Cars50K.csv,
 *                    Cars100K.csv, Cars500K.csv 
 *    5) Output files (optional): Sort.csv

 ********************************************************/

import java.util.*;
import java.io.*;

public class CarsDemo 
{
    public static void main(String[] args) throws IOException
    {
        File file = new File("Cars10K.csv");
        Scanner inputFile = new Scanner (file);

        int arraySize = inputFile.nextInt();
        String str = inputFile.nextLine();

        Cars[] carsToBeSorted = new Cars[arraySize];

        //read values from file into cars array
        for (int i=0; i< arraySize; i++)
        {
            str = inputFile.nextLine();
            carsToBeSorted[i] = new Cars(str);
        }

        //close scanner
        inputFile.close();
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 1 for Selection sort, 2 for Insertion sort, or 3 for Shell sort: ");
        int x = scanner.nextInt();

        if(x==1)
        {
            Selection.sort(carsToBeSorted); //By Zahra
        }
        else if(x==2)
        {
            Insertion.sort(carsToBeSorted); //byZahra
        }
        else if (x==3)
        {
            Shell.sort(carsToBeSorted); //By Zahra
        }
        else
        {
            System.out.println("invalid");
        }


        //write file
        PrintWriter newFile = new PrintWriter("Sort.csv");
        for( int i = 0; i<carsToBeSorted.length; i++ )
        {
            newFile.println(carsToBeSorted[i].toString());
        }

        newFile.close();
        scanner.close();
    }

}