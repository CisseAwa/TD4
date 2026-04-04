package sn.ac.l2gl.app.interfaces;

import sn.ac.l2gl.app.model.Entite;

@FunctionalInterface
public interface Transformer<Vehicule, S > {
    String apply(Vehicule v) ;

}
