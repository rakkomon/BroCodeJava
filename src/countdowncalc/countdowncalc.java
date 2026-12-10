package countdowncalc;

import java.util.Scanner;
import java.util.Random;
public class countdowncalc {
    public static void main(String[] args) throws InterruptedException{

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        // declare variables
        int start;
        int randomNum = random.nextInt(1,4);

        System.out.print("Enter a number to start \nthe countdown from: ");
        start = scanner.nextInt();

        for (int i = start; i > 0; i--){
            System.out.print(i + " ");
            Thread.sleep(500);
        }

        switch (randomNum){
            case 1 -> System.out.print("Your Chiikawa is: Rakko");
            case 2 -> System.out.print("Your Chiikawa is: Usagi");
            case 3 -> System.out.print("Your Chiikawa is: Shisa");
            case 4 -> System.out.print("Your Chiikawa is: Kurimanju");
        }

        scanner.close();
    }
}
