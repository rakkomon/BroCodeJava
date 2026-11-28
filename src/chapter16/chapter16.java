package chapter16;

public class chapter16 {
    public static void main(String[] args) {

        /*
        int score = 30;

        String passOrFail = (score >= 50) ? "PASS" : "FAIL";

        System.out.println(passOrFail);

        */

        /*
        int number = 6;

        String evenOrOdd = (number % 2 == 0) ? "Even" : "Odd";

        System.out.println(evenOrOdd);

        */

        /*
        int hours = 12;

        String noon = (hours > 12) ? "ITS LATE" : "ITS EARLY";

        System.out.println(noon);

        */

        int income = 39999;
        double result;

        double taxRate = (income >= 40000) ? 0.25 : 0.15;

        if (taxRate == 0.25){
            System.out.printf("Your tax rate is: %.2f \n", taxRate);
            result = income * taxRate;
            System.out.printf("Your taxable income is: %.2f", result);

        } else {
            System.out.printf("Your tax rate is: %.2f \n", taxRate);
            result = income * taxRate;
            System.out.printf("Your taxable income is: %.2f", result);
        }
    }
}
