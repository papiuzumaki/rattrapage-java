package model;

public class Employe {

    private String matricule;
    private String nom;
    private String prenom;
    private String departement;
    private double salaireBrut;

    // constructeur
    public Employe(String matricule, String nom, String prenom, String departement, double salaireBrut) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.departement = departement;
        this.salaireBrut = salaireBrut;
    }

    // getters
    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getDepartement() { return departement; }
    public double getSalaireBrut() { return salaireBrut; }

    // salaire net = salaire brut - 22% de charges
    public double calculerSalaireNet() {
        return salaireBrut - (salaireBrut * 0.22);
    }

    // affichage de la fiche employe
    public void afficher() {
        double charges = salaireBrut * 0.22;
        System.out.println("===== FICHE EMPLOYE =====");
        System.out.println("Matricule    : " + matricule);
        System.out.println("Nom          : " + nom);
        System.out.println("Prenom       : " + prenom);
        System.out.println("Departement  : " + departement);
        System.out.println("Salaire brut : " + (int) salaireBrut + " F");
        System.out.println("Charges (22%): " + (int) charges + " F");
        System.out.println("Salaire net  : " + (int) calculerSalaireNet() + " F");
        System.out.println("=========================");
    }
}
