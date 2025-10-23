import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez le nombre de termes : ");
        int k = input.nextInt();

        int a = 0, b = 1;

        System.out.print("Suite de Fibonacci : ");

        for (int i = 1; i <= k; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}
