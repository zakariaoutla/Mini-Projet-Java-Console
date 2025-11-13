import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    int studentId;
    String nom;
    String email;

    List<Cour> cour = new ArrayList<>();

    public Etudiant(int studentId, String nom, String email){
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
    }




    public void inscrire(Cour c) {

    }
    public void afficherCours(){
        System.out.println("Name: "+nom);


    }
}
