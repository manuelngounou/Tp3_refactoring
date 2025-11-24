package refactory;

public class OrderApp {

	/** 
	* Calcule le montant TTC d'une commande à partir du prix HT et de la quantité. 
	* 
	* @param prixUnitaire prix unitaire hors taxe 
	* @param quantite  nombre d'articles 
	* @return totalTtc (TVA 20 % incluse) 
	*/
	
    /*calcul du TotalTTC*/
	public static double calculTotal(double prixUnitaire, int quantite) {
    	return prixUnitaire * quantite + prixUnitaire * quantite * 0.2;     	
    }
    
	/*affichage du client*/
    public static void afficherClient(String nomClient, double prixUnitaire, int quantite, double totalTtc) {
        System.out.println("Client : " + nomClient); 
        System.out.println("Prix HT : " + prixUnitaire); 
        System.out.println("Quantité : " + quantite);
        System.out.println("Total TTC : " + totalTtc);
    }
    
    public static void main(String[] args) { 
        String nomClient1 = "Alice"; 
        double prixUnitaire1 = 10; 
        int quantite1 = 2; 
        double totalTtc1; 
 
        String nomClient2 = "Bob"; 
        double prixUnitaire2 = 15; 
        int quantite2 = 1; 
        double totalTtc2;

        totalTtc1 = calculTotal(prixUnitaire1, quantite1);
        afficherClient(nomClient1, prixUnitaire1, quantite1, totalTtc1);

        System.out.println("------------------------"); 
 
        totalTtc2 = calculTotal(prixUnitaire2, quantite2);
        afficherClient(nomClient2, prixUnitaire2, quantite2, totalTtc2);
 
        System.out.println("------------------------"); 
 
        double totalCommande= totalTtc1 + totalTtc2;
        if (totalCommande > 30) { 
            System.out.println("Réduction !"); 
        } else if(totalCommande > 20) {  
                System.out.println("Petite réduction !"); 
        } else { 
                System.out.println("Pas de réduction.");  
        } 
    } 
}
