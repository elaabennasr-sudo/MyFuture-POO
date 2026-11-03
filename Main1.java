import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Produit p = new Produit("102", "ecran", 400, 3);

        int choix;

        do {
            System.out.println("\n===== MENU PRODUIT =====");
            System.out.println("1. Afficher les informations du produit");
            System.out.println("2. Calculer la valeur du stock");
            System.out.println("3. Appliquer une remise de 10%");
            System.out.println("4. Quitter");
            System.out.println("Donner votre choix :");

            choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    p.afficher();
                    break;

                case 2:
                    double resultat = p.valeurStock();
                    System.out.println("La valeur du stock est : " + resultat);
                    break;

                case 3:
                    double prixFinal = p.appliquerRemise();
                    System.out.println("Le nouveau prix après remise est : " + prixFinal);
                    break;

                case 4:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 4);

        scanner.close();
    }
}