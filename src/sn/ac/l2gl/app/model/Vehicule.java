package sn.ac.l2gl.app.model;

public class Vehicule extends Entite{
    private final String immatriculation;
    private final String marque;
    private int kilometrage;
    private EtatVehicule etat;
    private final int annee;

    public Vehicule(Long id, String immatriculation, String marque, int annee, EtatVehicule disponible, int kilometrage) {
        super(id);
        if(immatriculation.isBlank()|| marque.isBlank() || kilometrage<0 || annee<1900){
            throw new IllegalArgumentException("Veuillez saisir des valeurs correctes!");
        }
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.annee = annee;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public int getAnnee() {
        return annee;
    }
    public void setKilometrage(int km){
        if(kilometrage>=0){
            throw new IllegalArgumentException("Kilométrage doit être positif");
        }
    }
    public void setEtat(EtatVehicule e){
        return ;
    }
    @Override
    public String afficher() {
        return  super.getId()+ immatriculation + "\n" + marque + " (" + kilometrage + ")" +"\n" + etat + "\n" +annee ;
    }
}
