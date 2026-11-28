package chapter18;

import java.util.Scanner;
public class chapter18 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String day;

        System.out.print("Enter a day: ");
        day = scanner.nextLine().toLowerCase();

        switch (day){
            case "monday", "tuesday", "wednesday", "thursday", "friday" ->
                    System.out.println("It is a weekday!");
            case "saturday", "sunday" -> System.out.println("It is weekend!");
            default -> System.out.println("It is not a day.");
        }
    }
}
