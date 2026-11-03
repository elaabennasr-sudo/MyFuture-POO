import java.util.Scanner;

public class Produit {
    private String reference;
    private String designation;
    private double prixHT;
    private int quantiteStock;

    public Produit(String ref, String des, double prix, int qte) {
        reference = ref;
        designation = des;
        prixHT = prix;
        quantiteStock = qte;
    }

    public String getReference() {
        return reference;
    }

    public String getDesignation() {
        return designation;
    }

    public double getPrixHT() {
        return prixHT;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public void setRef(String reference) {
        this.reference = reference;
    }

    public void setDes(String designation) {
        this.designation = designation;
    }

    public void setPrixHT(double prixHT) {
        this.prixHT = prixHT;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public double valeurStock() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Donner le prix HT :");
        double prix = scanner.nextDouble();

        System.out.println("Donner la quantité :");
        int qte = scanner.nextInt();

        double resultat = prix * qte;

        return resultat;
    }

    public double appliquerRemise() {
        double nouvPrix = prixHT - (prixHT * 10 / 100);
        return nouvPrix;
    }
    public double valeurStock() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Donner le prix HT :");
    double prix = scanner.nextDouble();

    System.out.println("Donner la quantité :");
    int qte = scanner.nextInt();

    double resultat = prix * qte;

    return resultat;
}
public void afficher() {
    System.out.println("Référence : " + reference);
    System.out.println("Désignation : " + designation);
    System.out.println("Prix HT : " + prixHT);
    System.out.println("Quantité en stock : " + quantiteStock);
}
 
}