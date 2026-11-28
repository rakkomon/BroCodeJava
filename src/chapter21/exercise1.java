package chapter21;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String res;

        System.out.print("Press Q to exit: ");
        res = scanner.nextLine();

        while (!res.equalsIgnoreCase("Q")){
            System.out.println("You are playing a game.");
            System.out.print("Press Q to exit: ");
            res = scanner.nextLine();
        }

        System.out.print("Exited the game, bye bye!");
    }
}
