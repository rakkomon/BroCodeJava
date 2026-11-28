package chapter13;

import java.util.Locale;

public class chapter14 {
    public static void main(String[] args){

        String name = "Bro Code";


        int length = name.length();
        char letter = name.charAt(0);
        int index = name.indexOf("o");
        int lastIndex = name.lastIndexOf("o");

        // name = name.toLowerCase();
        // name = name.toUpperCase();
        // name = name.trim();
        name = name.replace("o", "a");

        System.out.printf("The length is: %d\n", length);
        System.out.printf("The first letter is: %c\n", letter);
        System.out.println(index);
        System.out.println(lastIndex);
        System.out.println(name.isEmpty());

        if (name.isEmpty()){
            System.out.println("Your name is empty");
        } else {
            System.out.println("Hello " + name);
        }


    }
}
