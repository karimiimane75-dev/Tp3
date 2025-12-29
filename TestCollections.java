import java.util.LinkedList;
import java.util.HashSet;
import java.util.TreeMap;
import java.util.Map;

public class TestCollections {

    public static void main(String[] args) {

        
        LinkedList<Etudiant> listeEtudiants = new LinkedList<>();

        Etudiant e1 = new Etudiant(1, "Ali");
        e1.addNote(14);
        e1.addNote(16);

        Etudiant e2 = new Etudiant(2, "Meryem");
        e2.addNote(18);
        e2.addNote(17);

        Etudiant e3 = new Etudiant(3, "Iman");
        e3.addNote(12);
        e3.addNote(13);

        Etudiant e4 = new Etudiant(4, "Rida");
        e4.addNote(10);
        e4.addNote(11);

        Etudiant e5 = new Etudiant(1, "Ali"); 
        e5.addNote(15);

        listeEtudiants.add(e1);
        listeEtudiants.add(e2);
        listeEtudiants.add(e3);
        listeEtudiants.add(e4);
        listeEtudiants.add(e5);

        System.out.println("LinkedList :");
        for (Etudiant e : listeEtudiants) {
            System.out.println(e);
        }

        
        HashSet<Etudiant> setEtudiants = new HashSet<>(listeEtudiants);

        System.out.println("\nHashSet :");
        for (Etudiant e : setEtudiants) {
            System.out.println(e);
        }
        
        System.out.println("Pour l'exercice 5 : \n");
        
        TreeMap<Integer, Etudiant> treeMap = new TreeMap<>();

        treeMap.put(e1.getMatricule(), e1);
        treeMap.put(e2.getMatricule(), e2);
        treeMap.put(e3.getMatricule(), e3);
        treeMap.put(e4.getMatricule(), e4);
        treeMap.put(e5.getMatricule(), e5);
        
        System.out.println("TreeMap triée par matricule :");
        for (Map.Entry<Integer, Etudiant> entry : treeMap.entrySet()) {
            System.out.println("Matricule " + entry.getKey() + " -> " + entry.getValue());
        }
        
        System.out.println("\nListe des matricules : " + treeMap.keySet());
        System.out.println("Liste des étudiants : " + treeMap.values());
    }
}
