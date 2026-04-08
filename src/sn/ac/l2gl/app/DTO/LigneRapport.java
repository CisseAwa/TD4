package sn.ac.l2gl.app.DTO;

import sn.ac.l2gl.app.model.EtatVehicule;

public record  LigneRapport(String immat, String marque, EtatVehicule etat, int km){
    public LigneRapport {
    if(immat.isBlank()|| marque.isBlank() || km<0 ){
        throw new IllegalArgumentException("Veuillez saisir des valeurs correctes!");
    }
}
    }

