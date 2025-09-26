// Java program to divide numbers by 3 without rests

package com.numbers;

import java.util.ArrayList;
import java.util.List;

// Main class
public class Main {

    // Main method to run java program
    public static void main (String[] args) {

        // Creating ArrayList<Integer> with numbers
        List<Integer> list = new ArrayList<>();

        // Adding 9 elements from 1 to 9 in a list
        for (int element = 1; element < 10; element++) {
            list.add(element);
        }

        // Checking if elements of the list can be divided by 3 without rests

        // Iterating through the list
        for (int index = 0; index < list.size(); index++) {

            // Condition 'number % 3'
            if (list.get(index) % 3 == 0) {

                // Printing result to console
                System.out.println( list.get(index) + " can be divided by 3");

            } else {

                // Printing result to console
                System.out.println( list.get(index) + " cannot be divided by 3");

            }
        }
    }
}