import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrez a : ");
        double a = input.nextDouble();
        System.out.print("Entrez b : ");
        double b = input.nextDouble();
        System.out.print("Entrez c : ");
        double c = input.nextDouble();

        // Vérifier si les côtés forment un triangle
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Triangle valide.");
            
            if (a == b && b == c)
                System.out.println("Triangle équilatéral.");
            else if (a == b || a == c || b == c)
                System.out.println("Triangle isocèle.");
            else
                System.out.println("Triangle scalène.");
        } else {
            System.out.println("Ce n'est pas un triangle valide.");
        }
    }
}
