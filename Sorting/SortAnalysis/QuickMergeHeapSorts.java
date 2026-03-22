/********************************************************
 *
 *  Project :  Week 10 - Project: Sorting Algorithm Performance Analysis
 *  File    :  QuickMergeHeapSorts.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  11.09.25
 *
 *  Description : 
 *
 *    1) Program to compare the performance of three sorting algorithms 
 *      Quick Sort, Merge Sort, and Heap Sort on a large datasetuse.
 *      Use a GUI(Graphical User Interface) to select the algorithm, 
 *      read data from a file, and measure both execution time and memory 
 *      usage to generate a performance report.
 *    2) What data-structures are used: arrays Integer[], objects Runtime and Stopwatch
 *      and GUI
 *    3) What algorithms, techniques, etc. are used in implementing the data structures.
 *      - Quick sort, Merge sort, Heap sort
 *      - Runtime.getRuntime()
 *      - Stopwatch
 *    4) What input files are used.
 *      - largeAllowlist.txt
 *    5) What output files are generating (optional). None
 *  
 ********************************************************/
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class QuickMergeHeapSorts
{

    public static void main(String[] args) throws FileNotFoundException
    {
        
        
        Runtime runTime = Runtime.getRuntime();
        runTime.gc(); // clean up memory
        //long memoryBefore, memoryAfter, memoryUsed = 0;

        // TODO: Read numbers from file "largeAllowlist.txt"
        //Integer[] numbers = ...;  //Create numbers[] with size from the first number in largeAllowlist.txt
        File file = new File("largeAllowlist.txt");
        Scanner scanFile = new Scanner(file);
        int size = scanFile.nextInt();
        Integer[] numbers = new Integer[size];
        for(int i=0; i<size ; i++)
        {
            numbers[i]=scanFile.nextInt();
        }

        scanFile.close();


        // Create the selection window
        JFrame frame = new JFrame("Select Sorting Algorithm");
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JRadioButton quick = new JRadioButton("Quick Sort");
        JRadioButton merge = new JRadioButton("Merge Sort");
        JRadioButton heap = new JRadioButton("Heap Sort");

        ButtonGroup group = new ButtonGroup();
        group.add(quick);
        group.add(merge);
        group.add(heap);

        JButton submit = new JButton("Submit");
        frame.add(quick);
        frame.add(merge);
        frame.add(heap);
        frame.add(submit);

        frame.setVisible(true);

        // Handle the selection and run sorting inside the ActionListener
        submit.addActionListener(e ->
        {
            String selected = "";
            if (quick.isSelected())
            {
                selected = "Quick Sort";
            } else if (merge.isSelected())
            {
                selected = "Merge Sort";
            } else if (heap.isSelected())
            {
                selected = "Heap Sort";
            } else
            {
                selected = "No selection!";
            }

            frame.dispose(); // close the selection window

            //TODO Run the sorting and measure time/memory
            Stopwatch time = new Stopwatch();
           
            // Measure memory before creating objects
            long memoryBefore = runTime.totalMemory() - runTime.freeMemory(); 
           
            switch (selected)
            {
                case "Quick Sort":
                    //TODO: Add Quick sort method 
                    Quick.sort(numbers);
                    break;
                case "Merge Sort":
                   // TODO: Add Merge sort method 
                    Merge.sort(numbers);
                    break;
                case "Heap Sort":
                    //TODO: Add Heap sort method 
                    Heap.sort(numbers);
                    break;
                default:
                    System.out.println("No sorting algorithm selected.");
                    return;
            }
            
            //TODO: Calculate the elapsed time, and memeory used
            double elapTime = time.elapsedTime();

            runTime.gc();
            long memoryAfter = runTime.totalMemory() - runTime.freeMemory(); 
            long memoryUsed = memoryAfter - memoryBefore;


            // Print performance report
            //TODO: Complete the time section part and Print the report
            System.out.println("You selected: " + selected);
            System.out.printf("Time: %.4f seconds\n", elapTime);
            System.out.printf("Memory: %,d MBytes%n", memoryUsed / 1000000);

        });
    }
}

