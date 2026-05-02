package repository;

import model.Employe;

// stockage des employes en memoire
public class EmployeRepository {

    private Employe[] employes = new Employe[10];
    private int count = 0;

    public void ajouter(Employe e) {
        if (count >= employes.length) {
            System.out.println("Erreur : liste pleine, impossible d'ajouter.");
            return;
        }
        employes[count] = e;
        count++;
    }

    public Employe[] listerTous() {
        Employe[] liste = new Employe[count];
        for (int i = 0; i < count; i++) {
            liste[i] = employes[i];
        }
        return liste;
    }

    public Employe rechercherParMatricule(String matricule) {
        for (int i = 0; i < count; i++) {
            if (employes[i].getMatricule().equals(matricule)) {
                return employes[i];
            }
        }
        return null;
    }

    public int compter() {
        return count;
    }
}
