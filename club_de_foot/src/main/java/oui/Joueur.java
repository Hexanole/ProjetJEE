package oui;

public class Joueur {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String cin;
    private String password;

    // Constructeur par défaut
    public Joueur() {}

    // Constructeur avec paramètres
    public Joueur(String nom, String prenom, String email, String cin, String password) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cin = cin;
        this.password = password;
    }

    // Constructeur supplémentaire (utilisé pour des cas spécifiques)
    public Joueur(Object id, String nom, String prenom, String email, String cin, String password) {
        if (id instanceof Integer) {
            this.id = (int) id;
        }
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cin = cin;
        this.password = password;
    }

    // Getters et setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
