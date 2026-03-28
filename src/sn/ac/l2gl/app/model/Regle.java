package sn.ac.l2gl.app.model;

@FunctionalInterface
public interface Regle<Vehicule> {
    boolean test(Vehicule v);
}
