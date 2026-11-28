package chapter8;

import java.util.Random;

public class chapter8 {
    public static void main(String[] args){

        Random random = new Random();

        /*
        int number1;
        int number2;
        int number3;

        number1 = random.nextInt(1, 101);
        number2 = random.nextInt(1, 101);
        number3 = random.nextInt(1, 101);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        */

        boolean isHeads;

        isHeads = random.nextBoolean();

        if (isHeads == true) {
            System.out.println("It is heads");
        } else {
            System.out.println("It is tails");
        }

        System.out.println(isHeads);
    }
}
