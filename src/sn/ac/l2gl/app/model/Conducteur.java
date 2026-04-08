package sn.ac.l2gl.app.model;

public class Conducteur extends Entite{
    private final String nom;
    private final String permis;

    public Conducteur(Long id, String nom, String permis) {
        super(id);
        if ( nom.isBlank() || permis.isBlank()){
            throw new IllegalArgumentException("Veuillez saisir des valeurs correctes !");
        }
        this.nom = nom;
        this.permis = permis;
    }

    public String getNom() {
        return nom;
    }

    public String getPermis() {
        return permis;
    }

    @Override
    public String afficher() {
        return "Conducteur{" +
                "nom='" + nom + '\'' +
                ", permis='" + permis + '\'' +
                '}';
    }


}
