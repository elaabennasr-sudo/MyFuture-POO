import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Création du tableau de 3 étudiants
        étudiant[] etudiants = new étudiant[3];

        // 2. Saisie des coordonnées des 3 étudiants
        for (int i = 0; i < etudiants.length; i++) {

            System.out.println("\nEtudiant " + (i + 1));

            etudiants[i] = new étudiant("", "", "", 0, "");

            etudiants[i].saisirE(sc);
        }

        // 3. Affichage de l'âge maximum
        ageMax(etudiants);

        // 4. Menu
        int choix = 0;

        while (choix != 3) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Afficher les coordonnées des étudiants");
            System.out.println("2. Saisir et afficher les notes des étudiants");
            System.out.println("3. Quitter");

            System.out.print("Donner votre choix : ");
            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {

                case 1:

                    // Afficher les coordonnées
                    for (int i = 0; i < etudiants.length; i++) {

                        System.out.println("\nEtudiant " + (i + 1));
                        etudiants[i].afficherE();
                    }

                    break;

                case 2:

    // Création d'un tableau pour une seule note par étudiant
    double[] notes = new double[3];

    // Saisie d'une note pour chaque étudiant
    for (int i = 0; i < notes.length; i++) {

        System.out.println("\nEtudiant : " + etudiants[i].getNom());

        System.out.print("Donner une note : ");
        notes[i] = Double.parseDouble(sc.nextLine());
    }

    // Affichage des notes
    System.out.println("\n===== LES NOTES =====");

    for (int i = 0; i < notes.length; i++) {

        System.out.println(etudiants[i].getNom() + " : " + notes[i]);
    }

    break;
                case 3:

                    System.out.println("Fin du programme !");
                    break;

                default:

                    System.out.println("Choix invalide !");
            }
        }

        sc.close();
    }

    // Méthode pour calculer l'âge maximum
    public static void ageMax(étudiant[] etudiants) {

        int max = etudiants[0].getAge();

        for (int i = 1; i < etudiants.length; i++) {

            if (etudiants[i].getAge() > max) {
                max = etudiants[i].getAge();
            }
        }

        System.out.println("\nL'âge maximum est : " + max);
    }
}