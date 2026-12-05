/*
    Name: Solos Lymkhanakhom 
    Student ID: 690755911
    Source code: Tutorial 2 Abstract Data
    “I wrote this code myself and did not use generative AI to produce any part of it.”
*/


import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.StringTokenizer; 

public class Tutorial2{

    public static void main(String[] args) 
    throws FileNotFoundException {    
        // Setting arrays for every columns of file 
        double[] col1 = new double[100];
        double[] col2 = new double[100];
        int count = 0;

        // Reading Files 
        File data = new File("data.csv");
        Scanner in = new Scanner(data);
        
        // Seperate data in files to line and token 
        while (in.hasNextLine()){

            if (count >= col1.length){
                System.out.println("Warning! File is exceed 100 rows.");
                break; 
            }                                                       // Check file exceed 100 lines >> if exceed break the loop 


            String line = in.nextLine();                            // Create string for line
            StringTokenizer l = new StringTokenizer(line,",");      // Seperate token by StringTokenizer
            String token1 = l.nextToken();                          // Store column 1 values 
            String token2 = l.nextToken();                          // Store column 2 values


            // Change data type from string to double 
            double num1 = Double.parseDouble(token1);
            double num2 = Double.parseDouble(token2);
            
            // Store each value into different arrays 
            col1[count] = num1;
            col2[count] = num2;
            count++; 
        }

        //Close files 
        in.close(); 

        // Summation of each array 
        double sum1 = 0;
        for (int i = 0; i<count; i++) {
            sum1 = sum1 + col1[i];
        }

        double sum2 = 0;
        for (int j = 0; j<count; j++) {
            sum2 = sum2 + col2[j]; 
        }

        //Average each array 
        double avg1 = sum1/col1.length;
        double avg2 = sum2/col2.length;

        //Summation all values
        double tsum = sum1+sum2;

        // Print out numbers of rows(line) and summation of each columns
        System.out.println("Read " + count + "rows from data.csv");
        System.out.printf("Sum of column 1: %.2f%n", sum1);
        System.out.printf("Sum of column 2: %.2f%n", sum2);
        System.out.printf("Sum of all values: %.2f%n", tsum);
        System.out.printf("Average of column1: %.2f%n", avg1);
        System.out.printf("Average of column2: %.2f%n", avg2);
        
        // Ask for target number 
        Scanner targ = new Scanner(System.in);
        
        // While loop for input target number
        while (true) {
            System.out.printf("Search for (press Enter to finish): ");

            while (!targ.hasNextDouble()){
                System.out.println("Please re-enter decimal numbers (press Enter to finish): ");
                targ.nextLine();                    // Loop to check input = number 
            }
        
            String line = targ.nextLine();  
            if (line.isEmpty()){
                break;
            }                                       // Condition if no new input >> break the loop 

            double tg = Double.parseDouble(line);   // Change string >> double data 
            

            // Create index numbers 
            int index1 = LinearSearch(col1, count, tg);
            int index2 = LinearSearch(col2, count, tg);

            // Using LinearSearch method with conditions
            if (index1 != -1){
                System.out.println(tg + " found in column 1, row " + (index1+1));
            }
            else if (index2 != -1){
                System.out.println(tg + " found in column 2, row " + (index2+1));
            }
            else{
                System.out.println(tg + " is not found.");
            }

        }
 
    }

    // Method Linear search 
    
    public static int LinearSearch(double[] arr, int count, double target){
        for (int a = 0; a < count; a++){

            if (target == arr[a]) {
                return a;
                }
                                                // Return location of target 
        }

        return -1;                              // If absent in array return -1 

    }

}