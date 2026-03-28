package sn.ac.l2gl.app.app;

import sn.ac.l2gl.app.model.Action;
import sn.ac.l2gl.app.model.Comparator;
import sn.ac.l2gl.app.model.Regle;
import sn.ac.l2gl.app.model.Transformer;
import sn.ac.l2gl.app.service.ParcAutoService;

import java.util.Arrays;
import java.util.List;

public class Main {
    /*Liste des comportements à réaliser
    A — Tests (retournent VRAI/FAUX)
    1.Véhicule disponible ?
    Vérifie si le véhicule n’est pas en cours de location et qu’il n’est pas marqué comme indisponible.
    2.Véhicule en panne ?
    Contrôle l’état du véhicule pour savoir s’il est signalé comme défectueux ou hors service.
    3.Kilométrage > seuil ?
    Compare le kilométrage actuel du véhicule avec une valeur limite prédéfinie(seuil)
    4.Véhicule à réviser ?
    Détermine si le véhicule doit être révisé, soit parce que son kilométrage dépasse un seuil, soit parce que son année de mise en circulation est inférieure à une année seuil.
    5.Conducteur autorisé ?
    Vérifie si le permis du conducteur correspond au format attendu (par exemple, commence par "B").
    B — Transformations (retournent une valeur)
    6.Résumé véhicule (String)
    Génère une description textuelle synthétique du véhicule (ex. marque, modèle, année, immatriculation).
    7.Extraire immatriculation (String)
    Retourne uniquement la valeur de l’immatriculation du véhicule
    8.Calculer âge du véhicule (int)
    Calcule l’âge du véhicule en soustrayant son année de mise en circulation de l’année courante.
    9.Coût total d’un entretien (int)
    Additionne le coût de l’entretien et une taxe fixe pour obtenir le montant global.
    C — Actions (ne retournent rien)
    10.Marquer véhicule en révision
    Met à jour l’état du véhicule pour indiquer qu’il est en cours de révision.
    11.Augmenter kilométrage d’un véhicule de X
    Incrémente le kilométrage actuel du véhicule de la valeur X fournie.
    12.Terminer une location (mettre dateFin)
    Mettre à jour la date de fin de location pour signaler que le véhicule est rendu.
    D — Comparaison / Tri (ordre entre 2 éléments)
    13.Comparer deux véhicules par kilométrage (ordre croissant)
    Trie deux véhicules en fonction de leur kilométrage, du plus faible au plus élevé.
    14.Comparer deux véhicules par immatriculation (ordre alphabétique)
    Trie deux véhicules selon leur immatriculation, en respectant l’ordre alphabétique.

    #comportement |                           groupe |    signature pressentie

    1. Véhicule disponible ?                | Paquet 1 | (Vehicule v) -> boolean
    2. Véhicule en panne ?                  | Paquet 1 | (Vehicule v) -> boolean
    3. Kilométrage > seuil ?                | Paquet 1 | (Vehicule v) -> boolean
    4. Véhicule à réviser ?                 | Paquet 1 | (Vehicule v) -> boolean
    5. Conducteur autorisé ?                | Paquet 1 | (Conducteur c) -> boolean

    6. Résumé véhicule                      | Paquet 2 | (Vehicule v) -> String
    7. Extraire immatriculation             | Paquet 2 | (Vehicule v) -> String
    8. Calculer âge du véhicule             | Paquet 2 | (Vehicule v) -> int
    9. Coût total d’un entretien            | Paquet 2 | (Entretien e) -> int

    10. Marquer véhicule en révision        | Paquet 3 | (Vehicule v) -> void
    11. Augmenter kilométrage d’un véhicule | Paquet 3 | (Vehicule v, int x) -> void
    12. Terminer une location               | Paquet 3 | (Location l) -> void

    13. Comparer deux véhicules par km      | Paquet 4 | (Vehicule v1, Vehicule v2) -> int
    14. Comparer deux véhicules par immat.  | Paquet 4 | (Vehicule v1, Vehicule v2) -> int

     */
    import java.util.*;

        public static void main(String[] args) {
            ParcAutoService service = new ParcAutoService();

            // Flotte de test
            List<ParcAutoService.Vehicule> flotte = Arrays.asList(
                    new ParcAutoService.Vehicule("AA-111-AA", "Electrique"),
                    new ParcAutoService.Vehicule("BB-222-BB", "Diesel"),
                    new ParcAutoService.Vehicule("CC-333-CC", "Electrique"),
                    new ParcAutoService.Vehicule("DD-444-DD", "Hybride")
            );

            // Lambdas
            Regle estElectrique = v -> "Electrique".equals(v.getType());
            Regle immatriculationA = v -> v.getImmatriculation().startsWith("A");
            Transformer versImmatriculation = v -> v.getImmatriculation();
            Transformer versType = v -> v.getType();
            Action afficher = v -> System.out.println(v.getImmatriculation() + " - " + v.getType());
            Comparator cmpImmatriculation = (a, b) -> a.getImmatriculation().compareTo(b.getImmatriculation());

            // Démonstrations
            System.out.println("Électriques : " + service.filtrerVehicules(flotte, estElectrique));
            System.out.println("Immatriculation A : " + service.filtrerVehicules(flotte, immatriculationA));
            System.out.println("Mapper immatriculations : " + service.mapperVehicules(flotte, versImmatriculation));
            System.out.println("Mapper types : " + service.mapperVehicules(flotte, versType));
            service.appliquerSurVehicules(flotte, afficher);
            service.trierVehicules(flotte, cmpImmatriculation);
            System.out.println("Triés par immatriculation : " + flotte);
        }
    }

