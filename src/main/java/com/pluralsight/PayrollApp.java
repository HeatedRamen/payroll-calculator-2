package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollApp {
    public static void main(String[] args) throws IOException {

            FileReader fileReader = new FileReader("employees.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);
            String content = bufReader.readLine();
            Employee[] employees = new Employee[10];
            int counter = 0;

            while (content != null){
                String[] parsedContent = content.split("\\|");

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
            for (Employee employee : employees){
                if (employee != null) {
                    println(employee.toString());
                }
            }
            bufReader.close();
    }

    static void println(String message){
        System.out.println(message);
    }
}
