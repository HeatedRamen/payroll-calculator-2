package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollApp {
    // throws the exception not being able to find file
    public static void main(String[] args) throws IOException {

            // Opening and reading the employee file
            FileReader fileReader = new FileReader("employees.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);
            String content = bufReader.readLine();

            // Not really needed but kind of an array to hold all of the employees
            Employee[] employees = new Employee[10];

            // Array index
            int counter = 0;

            // Loop to go through the entire file
            while (content != null){

                // Parsing each line to get the proper information
                String[] parsedContent = content.split("\\|");

                // Try / catch to handle wrong line input ( I guess just the header, not really needed
                // as we can just have an extra readLine to skip it
                try {
                    employees[counter] = new Employee(
                            Integer.parseInt(parsedContent[0]),
                            parsedContent[1],
                            Double.parseDouble(parsedContent[2]),
                            Double.parseDouble(parsedContent[3]));
                    counter++;
                }
                catch (NumberFormatException e) {
                    //println("Header line");
                }
                content = bufReader.readLine();
            }

            // Output the information
            for (Employee employee : employees){
                if (employee != null) {
                    println(employee.toString());
                }
            }
            bufReader.close();
    }
    // Shortcut output method
    static void println(String message){
        System.out.println(message);
    }
}
