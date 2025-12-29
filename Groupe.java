import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Groupe {

    private String nomGroupe;
    private Map<Integer, Etudiant> etudiants;
    private Set<Personne> membres;

    public Groupe(String nomGroupe) {
   
    	this.nomGroupe = nomGroupe;
        this.etudiants = new HashMap<>();
        this.membres = new HashSet<>();
    }

  
    public void ajouterEtudiant(Etudiant e) {
        etudiants.put(e.hashCode(), e); 
    }

    
    public Etudiant rechercherEtudiant(int matricule) {
        return etudiants.get(matricule);
    }


    public void supprimerEtudiant(int matricule) {
        etudiants.remove(matricule);
    }

    
    public void afficherEtudiants() {
        for (Etudiant e : etudiants.values()) {
            System.out.println(e);
        }
    }

    
    public Map<Integer, Etudiant> getEtudiants() {
        return etudiants;
    }
    
    
   

    public void ajouterMembre(Personne p) { membres.add(p); }
    public void supprimerMembre(Personne p) { membres.remove(p); }
    public boolean rechercherMembre(Personne p) { return membres.contains(p); }
    public Set<Personne> getMembres() { return membres; }
    public String getNomGroupe() { return nomGroupe; }

    @Override
    public String toString() {
        return nomGroupe + " : " + membres.size() + " membres";
    }
}
