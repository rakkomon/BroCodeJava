package matrixsymbol;
import java.util.Scanner;

public class matrixsymbol {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int row;
        int column;
        String symbol;

        System.out.print("Enter the # of rows: ");
        row = scanner.nextInt();

        System.out.print("Enter the # of columns: ");
        column = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the symbol to use: ");
        symbol = scanner.nextLine();

        for (int i = 1; i <= row; i++){
            for (int j = 1; j <= column; j++){
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}
