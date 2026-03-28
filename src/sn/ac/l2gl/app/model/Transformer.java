package sn.ac.l2gl.app.model;

@FunctionalInterface
public interface Transformer<Vehicule> {
    String apply(Vehicule v) ;
}
