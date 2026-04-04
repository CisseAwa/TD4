package sn.ac.l2gl.app.interfaces;

import sn.ac.l2gl.app.model.Entite;

@FunctionalInterface
public interface Regle<Vehicule extends Entite> {
    boolean test(Vehicule v);
}
