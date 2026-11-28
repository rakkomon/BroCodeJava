package chapter14;

import java.util.Scanner;

public class chapter14 {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String email;

        System.out.print("Please enter your email: ");
        email = scanner.nextLine();

        if (email.contains("@")){
            String username = email.substring(0, email.indexOf("@"));
            String domain = email.substring(email.indexOf("@") + 1);

            System.out.println(username);
            System.out.println(domain);
            System.out.println(email);
        } else if (email.contains(" ")) {
            System.out.print("Email cannot contains spaces.");
        } else {
            System.out.print("Email is not valid.");
        }
        {

        }


    }
}
