/********************************************************
 *
 *  Project :  Heap Sort 
 *  File    :  Heap.java
 *  Name    :  Aaliyah Laxamana
 *
 *  Description : 
 *
 *    1) Purpose of the code is to sort a sequence of strings from 
 *       a standard input using heapsort
 *
 ********************************************************/

public class Heap {

    // This class should not be instantiated.
    private Heap() { }

    /**
     * Rearranges the array in ascending order, using the natural order.
     * @param pq the array to be sorted
     */
    public static void sort(Comparable[] pq) {
        int n = pq.length;
        for (int k = n/2; k >= 1; k--)
            sink(pq, k, n);
        while (n > 1) {
            exch(pq, 1, n--);
            sink(pq, 1, n);
        }
    }

   /************************************************************
    * Helper functions to restore the heap invariant
    ************************************************************/

    private static void sink(Comparable[] pq, int k, int n) {
        while (2*k <= n) {
            int j = 2*k;
            if (j < n && less(pq, j, j+1)) j++;
            if (!less(pq, k, j)) break;
            exch(pq, k, j);
            k = j;
        }
    }

   /************************************************************
    * Helper functions for comparisons and swaps.
    * Indices are "off-by-one" to support 1-based indexing.
    ************************************************************/
    private static boolean less(Comparable[] pq, int i, int j) {
        return pq[i-1].compareTo(pq[j-1]) < 0;
    }

    private static void exch(Object[] pq, int i, int j) {
        Object swap = pq[i-1];
        pq[i-1] = pq[j-1];
        pq[j-1] = swap;
    }

    // print array to standard output
    private static void show(Comparable[] a) {
        for (int i = 0; i < a.length; i++) {
           System.out.print(a[i]+" ");
            
        }
        System.out.println("");
    }

    /**
     * Reads in a sequence of strings from standard input; heapsorts them; 
     * and prints them to standard output in ascending order. 
     * @param args the command-line arguments
     */

    public static void main(String[] args) {
     //   String str = "FINLEXAM";
       //String[] a =  str.split("");
       Integer[] a = {6,7,4,3,1,8,9};
        show(a);
        Heap.sort(a);
        show(a);
    }
}