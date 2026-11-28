package weightconverter;

import java.util.Scanner;

public class weightconverter {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int option;
        double kgs;
        double lbs;
        double conKgs;
        double conLbs;

        System.out.println("Weight conversion program");
        System.out.println("-------------------------\n");

        System.out.println("1. Convert lbs to kgs");
        System.out.println("2. Convert kgs to lbs");
        System.out.print("Choose an option: ");
        option = scanner.nextInt();

        if (option == 1){
            System.out.print("Enter the weight in lbs: ");
            lbs = scanner.nextDouble();
            conLbs = lbs / 2.2046226218;
            System.out.printf("The new weight in kgs is: %.2f", conLbs);
        } else if (option == 2) {
            System.out.print("Enter the weight in kgs: ");
            kgs = scanner.nextDouble();
            conKgs = kgs * 2.205;
            System.out.printf("The new weight in kgs is: %.2f", conKgs);
        }else {
            System.out.println("Invalid number!");
        }
    }
}
