package compoundinterestcalc;

import java.util.Scanner;

public class compoundinterestcalc {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double principle;
        double interest;
        int compound;
        double total;
        int years;

        System.out.print("Enter the principle amount: ");
        principle = scanner.nextDouble();

        System.out.print("Enter the ineterest rate(%): ");
        interest = scanner.nextDouble();
        interest = interest/100;

        System.out.print("Enter the # of times compounded per year: ");
        compound = scanner.nextInt();

        System.out.print("Enter the # of years: ");
        years = scanner.nextInt();

        total = principle * Math.pow(1 + interest / compound, compound * years);

        System.out.printf("The amount after %d year/s is ¥%.2f", years,total);


    }
}
