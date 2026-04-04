package sn.ac.l2gl.app.model;

public abstract class Entite {
    private final Long id;

    protected Entite(Long id) {
        if(id==0){
            throw new IllegalArgumentException("L'id ne doit pas être null!");
        }
        this.id = id;
    }

    public final Long getId() {
        return null;
    }

    public abstract String afficher();
}
