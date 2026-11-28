package chapter12;

public class chapter11 {
    public static void main(String[] args){

        boolean isStudent = false;
        boolean isSenior = true;
        double price = 9.99;

        if (isStudent){
            if (isSenior){
                System.out.print("You get a senior discount of 20%.\n");
                System.out.print("You get a student discount of 10%.\n");
                price *= 0.7;
            } else {
                System.out.print("You will get a student discount of 10%.\n");
                price *= 0.9;
            }

        } else {
            if (isSenior){
                System.out.print("You get a senior discount of 20%.\n");
                price *= 0.8;
            } else {
                price *= 1;
            }
        }

        System.out.printf("The total will be $%.2f", price);
    }
}
