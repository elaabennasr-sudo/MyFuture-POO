public class tableaux {
    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        double[] moyenne = {10.50, 11.50, 14};

        for (int i = 0; i < 3; i++) {
            System.out.println(moyenne[i]);
        }

        System.out.println("La longueur du tableau moyenne est : " + moyenne.length);

        // Créer un nouveau tableau de 3 éléments
        double[] nombres = new double[3];

        // Saisir les valeurs
        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Donner la valeur :");
            nombres[i] = sc.nextDouble();
        }

    
        System.out.println("Les valeurs du tableau sont :");

        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i]);
        }

        sc.close();
        moyenne[1]=0;
        System.out.println("Le nouveau tableau est : ");
         for (int i = 0; i < 3; i++) {
            System.out.println(  moyenne[i]);
        }

        
double[] resultat = new double[3];

for (int i = 0; i < resultat.length; i++) {
    resultat[i] = moyenne[i] + nombres[i];
}

System.out.println("Le nouveau tableau est :");

for (int i = 0; i < resultat.length; i++) {
    System.out.println(resultat[i]);
}


    }
}