import java.util.Scanner;

public class PairImpair {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez un nombre : ");
        int n = input.nextInt();

        if (n % 2 == 0)
            System.out.println(n + " est pair.");
        else
            System.out.println(n + " est impair.");
    }
}
