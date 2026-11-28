package chapter14;

public class chapter14try {
    public static void main(String[] args){

        String email = "BROCODE@PROTONMAIL.COM";
        String userName = email.substring(0, email.indexOf("@"));
        String domain = email.substring(7);

        System.out.println(userName);
        System.out.println(domain);
    }
}
