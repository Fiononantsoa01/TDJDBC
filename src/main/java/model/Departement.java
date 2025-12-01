public class Departement {
    private int id_departement;
    private String nom_departement;

    public Departement(int id_departement, String nom_departement) {
        this.id_departement = id_departement;
        this.nom_departement = nom_departement;
    }

    public int getId_departement() {
        return id_departement;
    }

    public String getNom_departement() {
        return nom_departement;
    }

    public void setId_departement(int id_departement) {
        this.id_departement = id_departement;
    }

    public void setNom_departement(String nom_departement) {
        this.nom_departement = nom_departement;
    }

    @Override
    public String toString() {
        return "le departement numero "+ id_departement + "est " +nom_departement;
    }
}

