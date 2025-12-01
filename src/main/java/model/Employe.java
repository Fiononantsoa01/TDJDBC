import java.util.Date;

public class Employe {
    private int id_employe;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String matricule;
    private String poste;
    private Departement departement;
    private Date date_embauche;

    public Employe(int id_employe, String nom, String prenom, String email, String telephone, String matricule, String poste, Departement departement, Date date_embauche) {
        this.id_employe = id_employe;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.matricule = matricule;
        this.poste = poste;
        this.departement = departement;
        this.date_embauche = date_embauche;
    }

    public int getId_employe() {
        return id_employe;
    }

    public void setId_employe(int id_employe) {
        this.id_employe = id_employe;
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public Date getDate_embauche() {
        return date_embauche;
    }

    public void setDate_embauche(Date date_embauche) {
        this.date_embauche = date_embauche;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "id_employe=" + id_employe +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", matricule='" + matricule + '\'' +
                ", poste='" + poste + '\'' +
                ", departement=" + departement +
                ", date_embauche=" + date_embauche +
                '}';
    }
}
