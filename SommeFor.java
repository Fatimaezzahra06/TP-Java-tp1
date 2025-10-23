import java.util.Scanner;

public class SommeFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez n : ");
        int n = input.nextInt();

        int somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += i;
        }
        System.out.println("Somme (for) = " + somme);
    }
}
