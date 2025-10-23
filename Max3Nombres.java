import java.util.Scanner;

public class Max3Nombres {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrez a : ");
        int a = input.nextInt();
        System.out.print("Entrez b : ");
        int b = input.nextInt();
        System.out.print("Entrez c : ");
        int c = input.nextInt();

        int max = a;

        if (b > max)
            max = b;
        if (c > max)
            max = c;

        System.out.println("Le plus grand nombre est : " + max);
    }
}
