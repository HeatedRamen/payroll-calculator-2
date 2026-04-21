package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class PayrollApp {
    static Scanner input = new Scanner(System.in);
    static Employee[] employees = new Employee[10];
    // Employee array index
    static int counter = 0;
    public static void main(String[] args) {

        // Opening and reading file
        println("Enter the name of the file employee file to process:");
        String fileName = input.nextLine();

        try {
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufReader = new BufferedReader(fileReader);
            bufReader.readLine(); // Removes Header
            String content = bufReader.readLine();

            // Loop to go through the entire file
            while (content != null) {
                // Parsing each line to get the proper information
                String[] parsedContent = content.split("\\|");

                employees[counter] = new Employee(
                        Integer.parseInt(parsedContent[0]),
                        parsedContent[1],
                        Double.parseDouble(parsedContent[2]),
                        Double.parseDouble(parsedContent[3]));
                counter++;

                content = bufReader.readLine();
            }
            bufReader.close();
        } catch (IOException e) {
            println("File name cant be found");
            return;
        }

        // Get the write file name for the user
        println("Enter the name of the file you want to write");
        fileName = input.nextLine();

        // Split the string then get the extension
        String[] fileExtension = fileName.split("\\.");

        try {
            FileWriter writer = new FileWriter(fileName);
            BufferedWriter bufWriter = new BufferedWriter(writer);
            
            if (fileExtension[1].equalsIgnoreCase("csv")){
                writeCSV(bufWriter);
            } else if (fileExtension[1].equalsIgnoreCase("json")) {
                writeJSON(bufWriter);
            }
        } catch(IOException e){
            println("INVALID FILE NAME RAAAH");
        }
    }


    // Shortcut output method
    static void println(String message) {
        System.out.println(message);
    }
    static void writeCSV(BufferedWriter bufWriter) throws IOException{
    bufWriter.write("ID | Name | Gross Pay\n");
    for (Employee employee : employees){
        if (employee != null) {
            bufWriter.write(employee.getEmployeeID() + " | " + employee.getName() + " | " + employee.getGrossPay() + "\n");
        }
    }
    bufWriter.close();
    }
    static void writeJSON(BufferedWriter bufWriter) throws IOException{
    bufWriter.write("[\n");
    for (int i = 0 ; i < counter ; i++){
        if(i == counter - 1){
            bufWriter.write("\t{ \"id\" : " + employees[i].getEmployeeID() +
                                ", \"name\" : \"" + employees[i].getName() +
                                "\", \"grossPay\" : " + employees[i].getGrossPay()
                                + "}\n");
        }
        else {
            bufWriter.write("\t{ \"id\" : " + employees[i].getEmployeeID() +
                    ", \"name\" : \"" + employees[i].getName() +
                    "\", \"grossPay\" : " + employees[i].getGrossPay()
                    + "},\n");
        }
    }
    bufWriter.write("]");
    bufWriter.close();
    }

}
