import java.util.Scanner;

public class SommeWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez n : ");
        int n = input.nextInt();

        int somme = 0;
        int i = 1;
        while (i <= n) {
            somme += i;
            i++;
        }
        System.out.println("Somme (while) = " + somme);
    }
}
