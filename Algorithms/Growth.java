/************************************************
 * 
 * Project  :   Week 1 - Project Baby Growth
 * File     :   Growth.java
 * Name     :   Aaliyah Laxamana
 * Date     :   09.07.25
 * 
 * Description : 
 * 
 *      1) Purpose of code is to track a baby's 
 *         growth from birth to 36 months 
 *         given the baby's age (months) and 
 *         height (cm) and outputs the percentile 
 *         the baby is in.
 *      2) Data-structures used are: 2D array & 1D array
 *      3) Read from file, for loop, linear search
 *      4) Input files used was BabyGrowth.txt
 *      5) No output files are generating (optional).
 *      6) Methods implemented were main and findCol
 *
 ***********************************************/


import java.util.Scanner;
import java.io.*;
public class Growth 
{
    public static void main(String[]args) throws IOException
    {
        //create scanner pointed at file
        File babyFile = new File("BabyGrowth.txt");
        Scanner scanFile = new Scanner (babyFile);

        //create 2D array
        double[][] length = new double[37][9];

        //populate length 2D array
        for(int i=0 ; i<37 ; i++)
        {
            for(int j=0 ; j<9 ; j++)
            {
                length[i][j] = scanFile.nextDouble();
            }
            System.out.println();
        }

        System.out.println();

        //scanner pointed at keyboard
        Scanner keyboard = new Scanner(System.in);

        //prompt user for baby's age and height
        System.out.print("Enter the baby's age in month between birth(0) to 36 months: ");
        int babyAge = keyboard.nextInt();

        System.out.print("Enter the baby's height in centimeters between 41-104: ");
        double babyHeight = keyboard.nextDouble();

        //create 1D array for age row
        double[] babyAgeRow = new double[9];

        //copy row of values for the given babyAge from the 2D array
        for(int i=0 ; i<9 ; i++)
        {
            babyAgeRow[i] = length[babyAge][i];
        }

        //send babyAgeRow (array) and babyHeight (double)
        //to findCol method
        int column = findCol(babyAgeRow, babyHeight);

        double[] percentile = {3, 5, 10, 25, 50, 75, 90, 95, 97};
        
        //output baby's percentile
        //System.out.println("column is: "+column);
        System.out.println("Baby's percentile is: "+ percentile[column] +"%");

        //close scanner
        scanFile.close();
        keyboard.close();
    }

    /********************************************
     * 
    * Method :  findCol
    * 
    * Purpose :  The findCol method returns the
    *            index of the first number in babyAgeRow 
    *            that is higher than the baby's height.
    * 
    * Parameters :  row - array of babyAge row
    * height - double of babyheight 
    * 
    * Returns : This method returns int value
    *  for column for the baby's percentile array.
    * 
    ********************************************/

    public static int findCol(double[] row, double height)
    {
        int column=row.length-1;
        boolean doLoop = true;
        for(int i=0 ; i<row.length && doLoop ; i++)
        {
            if(row[i]>height)
            {
                column=i;
                doLoop = false;
            }

        }
        return column;
    }

}
