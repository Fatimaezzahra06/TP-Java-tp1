import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez un nombre : ");
        int n = input.nextInt();

        int étapes = 0;
        System.out.print(n + " ");

        while (n != 1) {
            if (n % 2 == 0)
                n = n / 2;
            else
                n = 3 * n + 1;
            System.out.print(n + " ");
            étapes++;
        }

        System.out.println("\nNombre d'étapes : " + étapes);
    }
}
