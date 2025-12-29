import java.util.*;

public class TestApplicationSet {

    public static void main(String[] args) {

        
        Personne p1 = new Personne("Ali", 25);
        Personne p2 = new Personne("Meryem", 20);
        Personne p3 = new Personne("Malak", 12);
        Personne p4 = new Personne("Rida", 5);
        Personne p5 = new Personne("Iman", 15);

        
        Groupe g1 = new Groupe("Groupe A");
        g1.ajouterMembre(p1);
        g1.ajouterMembre(p2);

        Groupe g2 = new Groupe("Groupe B");
        g2.ajouterMembre(p3);
        g2.ajouterMembre(p4);
        g2.ajouterMembre(p5);

        
        TreeMap<String, Groupe> groupes = new TreeMap<>();
        groupes.put(g1.getNomGroupe(), g1);
        groupes.put(g2.getNomGroupe(), g2);

        
        System.out.println("Liste des groupes et de leurs membres :");
        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
            for (Personne p : entry.getValue().getMembres()) {
                System.out.println("   " + p);
            }
        }

        
        Personne recherche = new Personne("Meryem", 20);
        System.out.println("\nRecherche de " + recherche.getNom() + " :");
        boolean trouve = false;
        for (Groupe g : groupes.values()) {
            if (g.rechercherMembre(recherche)) {
                System.out.println("Trouvé dans " + g.getNomGroupe());
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Personne non trouvée dans aucun groupe.");
        }
    }
}
