

public class Personne implements Comparable<Personne> {

   private String nom ;
   private int age ;
   
   public Personne(String nom , int age) {
	   this.nom = nom ;
	   this.age = age ;
   }
   
   @Override
   public boolean equals(Object o) {
	   if(this == o) return true ;
	   if(!(o instanceof Personne))return false ;
	   Personne p=(Personne) o ;
	   return age == p.age && nom.equals(p.nom);
   }
   @Override 
   public int hashCode() {
	   return nom.hashCode()+age ;
   }
   @Override
   public int compareTo(Personne autre) {
       return Integer.compare(this.age, autre.age);
   }

   @Override
   public String toString() {
	   return "Personne :{"+this.nom + ", l'age :"+this.age+ "}";
   }
   public String getNom() {
       return nom;
   }

   public int getAge() {
       return age;
   }
   
  
   
   
   
}
