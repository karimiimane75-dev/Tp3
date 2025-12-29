import java.util.ArrayList;
import java.util.Collections;

public class TestList {

	public static void main(String[] args) {
		ArrayList<Personne> personnes = new ArrayList<>();
       
		personnes.add(new Personne("Ali" , 25));
		personnes.add(new Personne("Meryem" , 20));
		personnes.add(new Personne("Malak" , 12));
		personnes.add(new Personne("Rida" , 5));
		personnes.add(new Personne("Iman" , 15));
		
		System.out.println("Liste non triée:");
		for(Personne p : personnes) {
			System.out.println(p);
		}
		
		Collections.sort(personnes);
		System.out.println("Liste triée par age :");
		 for (Personne p : personnes) {
	            System.out.println(p);
	        }
		 Personne pRecherche = new Personne("Meryem", 20);
	        System.out.println("Meryem existe ? " + personnes.contains(pRecherche));
	        personnes.remove(pRecherche);
	        System.out.println("\nListe après suppression :");
	        for (Personne p : personnes) {
	            System.out.println(p);
	        }
	        
	}

}
