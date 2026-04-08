package sn.ac.l2gl.app.service;

import sn.ac.l2gl.app.DTO.LigneRapport;
import sn.ac.l2gl.app.interfaces.Action;
import sn.ac.l2gl.app.interfaces.Comparator;
import sn.ac.l2gl.app.interfaces.Regle;
import sn.ac.l2gl.app.interfaces.Transformer;
import sn.ac.l2gl.app.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

import static java.util.Locale.filter;
import static java.util.stream.Collectors.toList;


public class ParcAutoService<Vehicule extends Entite> {
    private final List<LigneRapport> rapports= new ArrayList<>();
    private final List<Vehicule> AReviser= new ArrayList<>();
    private final List<Location> locations= new ArrayList<>();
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

    public List<LigneRapport> rapport() {
        return rapports.stream()
                .map(L -> new LigneRapport(
                        L.immat(),
                        L.marque(),
                        L.etat(),
                        L.km()
                )).toList();
    }

    public void DémarrerLocation(Location L){
        if(L.getVehicule().getEtat() != EtatVehicule.DISPONIBLE){
            throw new IllegalArgumentException("\"Impossible de louer : état actuel = \" + L.getVehicule().getEtat())");
        }
        L.getVehicule().setEtat(EtatVehicule.EN_LOCATION);
    }
    public void TerminerLocation(Location L){
        if(L.getVehicule().getEtat() != EtatVehicule.EN_LOCATION){
            throw new IllegalArgumentException("Vehicule non disponible!");
        }
        L.getVehicule().setEtat(EtatVehicule.DISPONIBLE);
    }
    public List<Vehicule> VaReviser (Predicate<Location> rules){
        return (List<Vehicule>) locations.stream()
                .filter(rules)
                .map(Location::getVehicule)
                .toList();
    }
    public void ajouterLocation(Location l) {
        if (l == null) return;

        locations.add(l);
    }

    }

