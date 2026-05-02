package service;

import model.Employe;
import repository.EmployeRepository;

// logique metier de l'application
public class EmployeService {

    private EmployeRepository repo = new EmployeRepository();

    // validations avant enregistrement
    public void inscrireEmploye(String matricule, String nom, String prenom, String departement, double salaireBrut) {

        if (matricule.isEmpty()) {
            System.out.println("Erreur : le matricule est vide.");
            return;
        }
        if (repo.rechercherParMatricule(matricule) != null) {
            System.out.println("Erreur : ce matricule existe deja.");
            return;
        }
        if (nom.isEmpty() || prenom.isEmpty()) {
            System.out.println("Erreur : le nom ou le prenom est vide.");
            return;
        }
        if (salaireBrut <= 0) {
            System.out.println("Erreur : le salaire doit etre superieur a 0.");
            return;
        }

        repo.ajouter(new Employe(matricule, nom, prenom, departement, salaireBrut));
        System.out.println("Employe enregistre avec succes.");
    }

    public void afficherTousLesEmployes() {
        Employe[] liste = repo.listerTous();
        if (liste.length == 0) {
            System.out.println("Aucun employe enregistre.");
            return;
        }
        for (int i = 0; i < liste.length; i++) {
            liste[i].afficher();
        }
    }

    public void rechercherEtAfficher(String matricule) {
        Employe e = repo.rechercherParMatricule(matricule);
        if (e == null) {
            System.out.println("Employe non trouve.");
        } else {
            e.afficher();
        }
    }

    // statistiques generales
    public void afficherStatistiques() {
        int total = repo.compter();
        if (total == 0) {
            System.out.println("Aucun employe enregistre.");
            return;
        }

        Employe[] liste = repo.listerTous();
        double totalBrut = 0;
        double totalNet = 0;

        for (int i = 0; i < liste.length; i++) {
            totalBrut += liste[i].getSalaireBrut();
            totalNet += liste[i].calculerSalaireNet();
        }

        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre d'employes  : " + total);
        System.out.println("Moyenne brut       : " + (int)(totalBrut / total) + " F");
        System.out.println("Moyenne net        : " + (int)(totalNet / total) + " F");
        System.out.println("========================");
    }
}
