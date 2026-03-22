/********************************************************
 *
 *  Project :  Three Sum Project
 *  File    :  ThreeSum
 *  Name    :  Aaliyah Laxamana
 *  Date    :  Fall 2025
 *
 *  Description :
 * 
 *    Purpose of code is to count and print all triplets (i, j, k)
 *    in an array of integers that sum to exactly 0,
 *    using a triply nested loop with O(n^3) cubic running time.
 *
 *
 ********************************************************/
import java.io.*;
import java.util.Scanner;

public class ThreeSum
{

    // Do not instantiate.
    private ThreeSum(){}

    /**
     * Prints to standard output the (i, j, k) with {@code i < j < k} such that
     * {@code a[i] + a[j] + a[k] == 0}.
     */

    public static void printAll(int[] a)
    {

        int n = a.length;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                for (int k = j + 1; k < n; k++)
                    if (a[i] + a[j] + a[k] == 0)
                        System.out.println(a[i] + " " + a[j] + " " + a[k]);
    }

    /**
     * Returns the number of triples (i, j, k) with {@code i < j < k} such that
     * {@code a[i] + a[j] + a[k] == 0}.
     *
     * @param a the array of integers
     * @return the number of triples (i, j, k) with {@code i < j < k} such that
     * {@code a[i] + a[j] + a[k] == 0}
     */
    public static int count(int[] a)
    {
        int n = a.length;
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                for (int k = j + 1; k < n; k++)
                    if ((a[i] + a[j] + a[k]) == 0)
                        count++;

        return count;
    }

    /**
     * Reads in a sequence of integers from a file, specified as a command-line
     * argument; counts the number of triples sum to exactly zero; prints out
     * the time to perform the computation.
     *
     * @param args the command-line arguments
     * @throws java.io.FileNotFoundException
     */
    public static void main(String[] args)
    {

        String path = System.getProperty("user.dir") + "\\src\\threesum\\1Kints.txt";
        try
        {
            File file = new File(path);

            Scanner scanner = new Scanner(file);
            int[] a = new int[1000];
            int i = 0;
            while (scanner.hasNext())
                a[i++] = scanner.nextInt();

            //printAll(a);
            Stopwatch timer = new Stopwatch();
            int count = count(a);
            System.out.println("elapsed time = " + timer.elapsedTime());
            System.out.println("count " + count);
        } catch (FileNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }
}