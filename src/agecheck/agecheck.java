package agecheck;

import java.util.Scanner;

public class agecheck {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        // Enter age
        // Tells eligibility
        int age;

        System.out.print("Please enter your age: ");
        age = scanner.nextInt();

        if (ageCheck(age)){
            System.out.print("You are eligible to get the Chiikawa plushie!");
        }else {
            System.out.print("You are NOT eligible to get the Chiikawa plushie!");
        }

        scanner.close();
    }
    static boolean ageCheck(int age){
        if (age < 18){
            return false;
        }else {
            return true;
        }
    }
}
