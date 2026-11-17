import java.util.Scanner;

public class étudiant {

    private String codeE;
    private String nom;
    private String prenom;
    private int age;
    private String ville;

    // Constructeur
    public étudiant(String codeE, String nom, String prenom, int age, String ville) {
        this.codeE = codeE;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.ville = ville;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    // Saisie des coordonnées
    public void saisirE(Scanner sc) {

        System.out.print("Donner le code : ");
        codeE = sc.nextLine();

        System.out.print("Donner le nom : ");
        nom = sc.nextLine();

        System.out.print("Donner le prénom : ");
        prenom = sc.nextLine();

        System.out.print("Donner l'âge : ");
        age = Integer.parseInt(sc.nextLine());

        System.out.print("Donner la ville : ");
        ville = sc.nextLine();
    }

    // Affichage des coordonnées
    public void afficherE() {

        System.out.println("Code : " + codeE);
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Age : " + age);
        System.out.println("Ville : " + ville);
    }
}