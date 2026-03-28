package sn.ac.l2gl.app.model;

@FunctionalInterface
public interface Action<Vehicule>{
    void accept (Vehicule v);
}
