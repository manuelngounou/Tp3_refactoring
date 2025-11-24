package refactory;

public class OrderApp {

    public static void main(String[] args) { 
        String nomClient1 = "Alice"; 
        double prixUnitaire1 = 10; 
        int quantite1 = 2; 
        double totalTtc1 = prixUnitaire1 * quantite1 + prixUnitaire1 * quantite1 * 0.2; 
 
        String nomClient2 = "Bob"; 
        double prixUnitaire2 = 15; 
        int quantite2 = 1; 
        double totalTtc2 = prixUnitaire2 * quantite2 + prixUnitaire2 * quantite2 * 0.2; 
 
        System.out.println("Client : " + nomClient1); 
        System.out.println("Prix HT : " + prixUnitaire1); 
        System.out.println("Quantité : " + quantite1); 
        System.out.println("Total TTC : " + totalTtc1); 
 
        System.out.println("------------------------"); 
 
        System.out.println("Client : " + nomClient2); 
        System.out.println("Prix HT : " + prixUnitaire2); 
        System.out.println("Quantité : " + quantite2); 
        System.out.println("Total TTC : " + totalTtc2); 
 
        System.out.println("------------------------"); 
 
        if (totalTtc1 + totalTtc2 > 30) { 
            System.out.println("Réduction !"); 
        } else { 
            if (totalTtc1 + totalTtc2 > 20) { 
                System.out.println("Petite réduction !"); 
            } else { 
                System.out.println("Pas de réduction."); 
            } 
        } 
    } 
}
