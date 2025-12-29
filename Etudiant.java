import java.util.ArrayList;

public class Etudiant {

    private int matricule;
    private String nom;
    private ArrayList<Double> notes;

    
    public Etudiant(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        this.notes = new ArrayList<>();
    }
   
    
    public int getMatricule() {
		return matricule;
	}


	public void setMatricule(int matricule) {
		this.matricule = matricule;
	}


	public void addNote(double note) {
        notes.add(note);
    }

    
    public double calculerMoyenne() {
        if (notes.isEmpty()) return 0;

        double somme = 0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.size();
    }

    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Etudiant)) return false;
        Etudiant e = (Etudiant) o;
        return matricule == e.matricule;
    }

    
    @Override
    public int hashCode() {
        return Integer.hashCode(matricule);
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "matricule=" + matricule +
                ", nom='" + nom + '\'' +
                ", moyenne=" + calculerMoyenne() +
                '}';
    }
}
