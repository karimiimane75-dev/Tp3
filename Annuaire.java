import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Annuaire {

    private Map<String, Contact> contacts;

    
    public Annuaire() {
        contacts = new HashMap<>();
    }

   
    public void ajouterContact(Contact c) {
        contacts.put(c.getNom(), c);
    }

 
    public Contact rechercherContact(String nom) {
        return contacts.get(nom);
    }

   
    public void supprimerContact(String nom) {
        contacts.remove(nom);
    }

   
    public void afficherContactsTries() {
        TreeMap<String, Contact> treeMap = new TreeMap<>(contacts);

        for (Contact c : treeMap.values()) {
            System.out.println(c);
        }
    }

   
    public static void main(String[] args) {

        Annuaire annuaire = new Annuaire();

       
        annuaire.ajouterContact(new Contact("Ali", "0612345678"));
        annuaire.ajouterContact(new Contact("Meryem", "0623456789"));
        annuaire.ajouterContact(new Contact("Iman", "0634567890"));
        annuaire.ajouterContact(new Contact("Rida", "0645678901"));
        annuaire.ajouterContact(new Contact("Malak", "0656789012"));

       
        System.out.println("Recherche de Meryem :");
        System.out.println(annuaire.rechercherContact("Meryem"));

        
        System.out.println("Contacts triés par nom :");
        annuaire.afficherContactsTries();

       
        annuaire.supprimerContact("Rida");
        System.out.println("Après suppression de Rida :");
        annuaire.afficherContactsTries();
    }
}
