/********************************************************
 *
 *  Project :  Week 8 - Project Sorting Cars
 *  File    :  Cars.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  10.20.25
 *
 *  Description : 
 *
 *    1) Purpose of the code is to represent Car objects.
 *    2) Data-structures are used: Arrays
 *    3) Algorithms used: comparisons
 *    4) Input files: Cars1K.csv, Cars10K.csv, Cars20K.csv, Cars50K.csv,
 *                    Cars100K.csv, Cars500K.csv 
 *    5) Output files (optional): Sort.csv

 ********************************************************/
package car_random_generator;


public class Cars implements Comparable<Cars>
{
    private String licence_number;
    private String state;
    private int year;
    private String color;
    private String model;
   
    
     //Parsing Constructor
    public Cars(String record)//09:08:45
    {
        String[] fields =  record.split(",");
        licence_number = fields[0];
        state = fields[1];
        year = Integer.parseInt(fields[2]);
        color = fields[3];
        model = fields[4];
    }

    public String toString()
    {
        return "  " +year +','+ state + ','+ licence_number + ','+ color + "," + model;
    }
    
    public int compareTo(Cars that)
    {
        if(this.year < that.year ) return -1;
        if(this.year > that.year ) return +1;
        if(this.state.compareTo(that.state) != 0 ) return this.state.compareTo(that.state);
        if(this.licence_number.compareTo(that.licence_number) != 0 ) return this.licence_number.compareTo(that.licence_number);
        return 0;
    }
   
   
    
}
