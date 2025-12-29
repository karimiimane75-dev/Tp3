import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;

public class TestSet {

	public static void main(String[] args) {
		Set<Personne> hashSet = new HashSet<>();
		Set<Personne>treeSet = new TreeSet<>();
		
		Personne p1 = new Personne("Ali", 25);
        Personne p2 = new Personne("Meryem", 20);
        Personne p3 = new Personne("Iman", 15);
        Personne p4 = new Personne("Ali", 25);   
        Personne p5 = new Personne("Rida", 30);
        
        hashSet.add(p1);
        hashSet.add(p2);
        hashSet.add(p3);
        hashSet.add(p4);
        hashSet.add(p5);

        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);
        treeSet.add(p4);
        treeSet.add(p5);
        
        System.out.println("HashSet :");
        for (Personne p : hashSet) {
            System.out.println(p);
        }

        System.out.println("\nTreeSet (tri par âge) :");
        for (Personne p : treeSet) {
            System.out.println(p);
        }
        
        Set<Personne> treeSetNomDesc = new TreeSet<>(
                Comparator.comparing(Personne::getNom).reversed()
            );
        
        treeSetNomDesc.addAll(hashSet);

        System.out.println("\nTreeSet (tri par nom décroissant) :");
        for (Personne p : treeSetNomDesc) {
            System.out.println(p);
        }
        
        
	}

}
