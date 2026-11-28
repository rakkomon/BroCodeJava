package chapter20;

public class chapter20 {
    public static void main(String[] args){

        double temp = 31;
        boolean isSunny = false;

        if (temp <= 30 && temp >= 0 && isSunny){
            System.out.println("The weather is GOOD! It is sunny outside.");
        } else if (temp <= 30 && temp >= 0 && !isSunny) {
            System.out.println("The weather is GOOD! It is cloudy outside.");
        } else if (temp < 0 || temp > 0) {
            System.out.println("The weather is bad.");
        }
    }
}
