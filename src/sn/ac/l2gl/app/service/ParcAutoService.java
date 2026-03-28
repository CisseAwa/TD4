package sn.ac.l2gl.app.service;
import sn.ac.l2gl.app.model.Action;
import sn.ac.l2gl.app.model.Comparator;
import sn.ac.l2gl.app.model.Transformer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParcAutoService<Vehicule> {
    public <Vehicule, Regle> List<Vehicule> filtrerVehicules(List<Vehicule> src, Regle regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.test(v)) {
                resultat.add(v);
            }
        }
        return resultat;
    }
    public static class Vehicule {
        private String immatriculation;
        private String type;

        public Vehicule(String immatriculation, String type) {
            this.immatriculation = immatriculation;
            this.type = type;
        }

        public String getImmatriculation() { return immatriculation; }
        public String getType() { return type; }
    }

    public List<String> mapperVehicules(List<Vehicule> src, Transformer f) {
        List<String> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            resultat.add((String) f.apply(v));
        }
        return resultat;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Action action) {
        for (Vehicule v : src) {
            action.accept(v);
        }
    }
    public void trierVehicules(List<Vehicule> src, Comparator cmp) {
        Collections.sort(src, (v1, v2) -> cmp.compare(v1, v2));
    }
}
