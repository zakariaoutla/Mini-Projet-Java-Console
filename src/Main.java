import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Etudiant> etudiants = new ArrayList<>();
        List<Instructeur> instructeurs = new ArrayList<>();
        List<Cour> cour = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int choic = 0;

        do {
            System.out.println("=== Menu Gestion des Cours ===");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Ajouter un instructeur");
            System.out.println("3. Ajouter un cours");
            System.out.println("4. Inscrire un étudiant à un cours");
            System.out.println("5. Assigner un instructeur à un cours");
            System.out.println("6. Afficher les détails d’un cours");
            System.out.println("7. Quitter");

            try {
            System.out.println("=== Entre choice: ");
            choic = input.nextInt();

            switch (choic){
                case 1:
                    System.out.println("===Ajoute un étudiant===");
                    System.out.println("Entre ID: ");
                    int studentId = input.nextInt();
                    System.out.println("Entre name: ");
                    String nom = input.next();
                    System.out.println("Entre email: ");
                    String email = input.next();
                    Etudiant e = new Etudiant(studentId, nom, email);
                    etudiants.add(e);
                    System.out.println("Étudiant ajoute avec succès !");
                    break;
                case 2:
                    System.out.println("===Ajouter un instructeur===");
                    System.out.println("Entre ID");
                    int instructorId = input.nextInt();
                    System.out.println("Entre name: ");
                    String name = input.next();
                    System.out.println("Entre specialisation: ");
                    String specialisation = input.next();
                    Instructeur i = new Instructeur(instructorId, name,specialisation );
                    instructeurs.add(i);
                    System.out.println("Instructeur ajoute avec succès !");
                    break;
                case 3:
                    System.out.println("===Ajouter un cours===");
                    System.out.println("Entre ID");
                    int courseId = input.nextInt();
                    System.out.println("Entre title: ");
                    String title = input.next();
                    System.out.println("Entre description: ");
                    String description = input.next();
                    Cour c = new Cour(courseId, title, description);
                    cour.add(c);
                    System.out.println("Cour ajoute avec succès !");
                    break;
                case 4:
                    System.out.println("Inscrire un étudiant à un cours");
                    break;
                case 5:
                    System.out.println("Assigner un instructeur à un cours");
                    break;
                case 6:
                    System.out.println("Afficher les détails d’un cours");
                    break;
                case 7:
                    System.out.println("Quitter");
                    break;
                default:
                    System.out.println("Invalid choic");

            }
        }catch (InputMismatchException e){
                System.out.println("Entre value");
            }


        }while (choic !=7);

        }
    }