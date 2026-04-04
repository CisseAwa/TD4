package sn.ac.l2gl.app.service;

import sn.ac.l2gl.app.interfaces.Action;
import sn.ac.l2gl.app.interfaces.Comparator;
import sn.ac.l2gl.app.interfaces.Regle;
import sn.ac.l2gl.app.interfaces.Transformer;
import sn.ac.l2gl.app.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ParcAutoService<Vehicule extends Entite> {
    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Regle<Vehicule> regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.test(v)) resultat.add(v);
        }
        return resultat;
    }


    public List<String> mapperVehicules(List<Vehicule> src, Transformer<Vehicule, String> f) {
        List<String> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            resultat.add(f.apply(v));
        }
        return resultat;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Action<Vehicule> action) {
        for (Vehicule v : src) {
            action.accept(v);
        }
    }
    public void trierVehicules(List src, Comparator<Vehicule> cmp) {
        Collections.sort(src, (v1, v2) -> cmp.compare((Vehicule) v1, (Vehicule) v2));
    }
}
