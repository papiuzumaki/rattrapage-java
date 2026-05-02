package presentation;

import java.util.Scanner;
import service.EmployeService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeService service = new EmployeService();
        int choix = 0;

        while (choix != 5) {

            System.out.println("\n===== GESTION DES EMPLOYES =====");
            System.out.println("1. Ajouter un employe");
            System.out.println("2. Afficher tous les employes");
            System.out.println("3. Rechercher un employe par matricule");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.println("================================");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("=== Ajout d'un employe ===");
                    System.out.print("Matricule   : ");
                    String matricule = sc.nextLine();
                    System.out.print("Nom         : ");
                    String nom = sc.nextLine();
                    System.out.print("Prenom      : ");
                    String prenom = sc.nextLine();
                    System.out.print("Departement : ");
                    String dept = sc.nextLine();
                    System.out.print("Salaire brut: ");
                    double salaire = sc.nextDouble();
                    sc.nextLine();
                    service.inscrireEmploye(matricule, nom, prenom, dept, salaire);
                    break;

                case 2:
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    System.out.print("Matricule a rechercher : ");
                    String mat = sc.nextLine();
                    service.rechercherEtAfficher(mat);
                    break;

                case 4:
                    service.afficherStatistiques();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        }

        sc.close();
    }
}
