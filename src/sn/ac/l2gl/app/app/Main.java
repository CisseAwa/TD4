package sn.ac.l2gl.app.app;

import sn.ac.l2gl.app.DTO.LigneRapport;
import sn.ac.l2gl.app.interfaces.Action;
import sn.ac.l2gl.app.interfaces.Comparator;
import sn.ac.l2gl.app.interfaces.Regle;
import sn.ac.l2gl.app.interfaces.Transformer;
import sn.ac.l2gl.app.model.*;
import sn.ac.l2gl.app.repo.InMemoryCrud;
import sn.ac.l2gl.app.service.ParcAutoService;

import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.function.Predicate;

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
        public static void main(String[] args) {

            // ── Données de test
            Vehicule v1 = new Vehicule(1L, "DK-1234-AB", "Toyota",  2018, EtatVehicule.DISPONIBLE,  45000);
            Vehicule v2 = new Vehicule(2L, "DK-5678-CD", "Peugeot", 2015, EtatVehicule.EN_PANNE,  120000 );
            Vehicule v3 = new Vehicule(3L, "DK-9012-EF", "Renault",  2022,  EtatVehicule.EN_LOCATION, 8000);
            Vehicule v4 = new Vehicule(4L, "DK-3456-GH", "Hyundai", 2016, EtatVehicule.EN_REVISION, 75000);

            Conducteur c1 = new Conducteur(1L, "Moussa Diallo",   "B-00123");
            Conducteur c2 = new Conducteur(2L, "Awa Ndiaye",      "A-99456");

            Entretien e1 = new Entretien(1L, v1, LocalDate.of(2024, 3, 10), "Vidange", 25000);
            Entretien e2 = new Entretien(2L, v2, LocalDate.of(2024, 6, 5),  "Freins",  80000);

            Vehicule v5= new Vehicule(8L, "DK-8012-IB", "Chevrolet",  2022, EtatVehicule.DISPONIBLE, 8000);
            Vehicule v6 = new Vehicule(9L, "DK-3456-KC", "Porche", 2019, EtatVehicule.EN_LOCATION, 75000);

            Location l1 = new Location(1L, v3, c1, LocalDate.of(2025, 1, 15), 15000);
            Location l3 = new Location(2L, v5, c2, LocalDate.of(2026, 2, 23), 20000);
            Location l4 = new Location(4L, v6, c1, LocalDate.of(2026, 4, 1), 15500);
            //l1.terminer(LocalDate.of(2025, 1, 20));

            List<Vehicule> flotte = new ArrayList<>(List.of(v1, v2, v3, v4));
            ParcAutoService service = new ParcAutoService();
            InMemoryCrud<Vehicule> service1 = new InMemoryCrud<Vehicule>();
            InMemoryCrud<Location> service2 = new InMemoryCrud<Location>();


            // ── A — TESTS (boolean)

            // 1. Véhicule disponible ?
            Regle<Vehicule> estDisponible =v -> v.getEtat() == EtatVehicule.DISPONIBLE;
            System.out.println("=== 1. Disponibles ===");
            service.filtrerVehicules(flotte, estDisponible).forEach(v -> System.out.println("  " + v4.afficher ()));


            // 2. Véhicule en panne ?
            Regle<Vehicule> estEnPanne =v -> v.getEtat() == EtatVehicule.EN_PANNE;
            System.out.println("=== 2. En panne ===");
            service.filtrerVehicules(flotte, estEnPanne).forEach(v -> System.out.println("  " + v1.afficher ()));


            // 3. Kilométrage > seuil ?
            int seuilKm = 50000;
            Regle<Vehicule> kmDepasse =v -> v.getKilometrage() > seuilKm;
            System.out.println("=== 3. Km > " + seuilKm + " ===");
            service.filtrerVehicules(flotte, kmDepasse).forEach(v -> System.out.println("  " + v2.afficher ()));

            // 4. À réviser : km > seuil OU année < seuilAnnée
            int seuilAnnee = 2017;
            Regle<Vehicule> aReviser =v -> v.getKilometrage() > seuilKm || v.getAnnee() < seuilAnnee;
            System.out.println("=== 4. À réviser ===");
            service.filtrerVehicules(flotte, aReviser) .forEach(v -> System.out.println("  " + v3.afficher ()));

            // 5. Conducteur autorisé (permis commence par 'B')
            Regle<Conducteur> conducteurAutorise =
                    c -> c.getPermis().startsWith("B");
            System.out.println("=== 5. Conducteurs autorisés (permis B) ===");
            for (Conducteur c : List.of(c1, c2)) {
                System.out.println("  " + c.getNom() + " → " + conducteurAutorise.test(c));
            }

            // ── B — TRANSFORMATIONS ──────────────────────────────────────────

            // 6. Résumé véhicule (String)
            Transformer<Vehicule, String> resume =
                    v -> v.getMarque() + " (" + v.getImmatriculation() + ")";
            System.out.println("=== 6. Résumés ===");
            service.mapperVehicules(flotte, resume).forEach(s -> System.out.println("  " + s));


            // 7. Extraire immatriculation
            Transformer<Vehicule, String> extractImmat =v -> v.getImmatriculation();
            System.out.println("=== 7. Immatriculations ===");
            service.mapperVehicules(flotte, extractImmat).forEach(s -> System.out.println("  " + s));

            // 8. Âge du véhicule
            int anneeActuelle = LocalDate.now().getYear();
            Transformer<Vehicule, Integer> age =
                    v -> String.valueOf(anneeActuelle - v.getAnnee());
            System.out.println("=== 8. Âges ===");
            for (Vehicule v : flotte) {
                System.out.println("  " + v.getImmatriculation() + " → " + age.apply(v) + " ans");
            }

            // 9. Coût total entretien
            int taxe = 5000;
            Transformer<Entretien, Integer> coutTotal =
                    ent -> String.valueOf(ent.getCout() + taxe);
            System.out.println("=== 9. Coût total entretiens ===");
            for (Entretien ent : List.of(e1, e2)) {
                System.out.println("  " + ent.getDescription() + " → " + coutTotal.apply(ent) + " FCFA");
            }

            // ── C — ACTIONS ──────────────────────────────────────────────────

            // 10. Marquer en révision
            Action<Vehicule> mettreEnRevision =
                    v -> v.setEtat(EtatVehicule.EN_REVISION);
            System.out.println("=== 10. Mettre v1 en révision ===");
            mettreEnRevision.accept(v1);
            System.out.println("  " + v1.afficher());

            // 11. Augmenter kilométrage de X km
            //int ajoutKm = 500;
            //Action<Vehicule> augmenterKm =v-> v1.setKilometrage(v1.getKilometrage() + ajoutKm);
            //System.out.println("=== 11. Augmenter km de " + ajoutKm + " ===");
            //service.appliquerSurVehicules(flotte, augmenterKm);
            //flotte.forEach(v -> System.out.println("  " + v1.getImmatriculation() + " → " + v1.getKilometrage() + " km"));

            // 12. Terminer une location
            Location l2 = new Location(2L, v4, c2, LocalDate.of(2025, 3, 1), 12000);
            Action<Location> terminerLocation =
                    loc -> loc.terminer(LocalDate.of(2025, 3, 5));
            System.out.println("=== 12. Terminer location ===");
            terminerLocation.accept(l2);
            System.out.println("  " + l2.afficher());

            // ── D — COMPARAISONS / TRI

            // 13. Trier par kilométrage croissant
            Comparator<Vehicule> parKm =
                    (a, b) -> Integer.compare(a.getKilometrage(), b.getKilometrage());
            System.out.println("=== 13. Tri par km croissant ===");
            service.trierVehicules(flotte, parKm);
            flotte.forEach(v -> System.out.println("  " + v.getImmatriculation() + " → " + v.getKilometrage() + " km"));

            // 14. Trier par immatriculation (alphabétique)
            Comparator<Vehicule> parImmat =
                    (a, b) -> a.getImmatriculation().compareTo(b.getImmatriculation());
            System.out.println("=== 14. Tri par immatriculation ===");
            service.trierVehicules(flotte, parImmat);
            flotte.forEach(v -> System.out.println("  " + v.getImmatriculation()));

            System.out.println("------Affichage-----------");
            System.out.println(v1.afficher());
            System.out.println(c2.afficher());
            System.out.println(e1.afficher());
            System.out.println(l1.afficher());


            System.out.println("------------Optional-------------------");
            service1.create(new Vehicule(5L,"BJL-003","BMW",2023,EtatVehicule.EN_LOCATION,5000));
            service1.create(new Vehicule(3L,"BJL-005","KIA",2022,EtatVehicule.DISPONIBLE,10000));
            Vehicule v01= service1.readOpt(5L).orElse(new Vehicule(7L, "DK-3456-AC", "Mercedes", 2024, EtatVehicule.DISPONIBLE, 85000));
            Vehicule v02= service1.readOpt(3L).orElseThrow();
            System.out.println(v01.afficher());
            System.out.println(v02.afficher());
            service1.readOpt(5L).ifPresent(v->System.out.println(v.afficher()));

            System.out.println("------------Rapport-------------------");
            List<LigneRapport> rapport=List.of(
                    new LigneRapport("DK-0408","Bugati",EtatVehicule.DISPONIBLE,1000),
                    new LigneRapport("DK-2345","Audi",EtatVehicule.EN_LOCATION,30000),
                    new LigneRapport("DK-070B","Férari",EtatVehicule.EN_REVISION,100000)
            );
            rapport.forEach(System.out::println);

            System.out.println("------------Location-------------------");
            service.DémarrerLocation(l3);
            service.TerminerLocation(l4);
            System.out.println(v5.afficher());
            System.out.println(v6.afficher());

            service.ajouterLocation(l1);
            service.ajouterLocation(l2);
            service.ajouterLocation(l3);
            service.ajouterLocation(l4);
            int year = LocalDate.now().getYear();
            Predicate<Location> rules = l -> l.getVehicule().getKilometrage() > 1000 || year-l.getVehicule().getAnnee() > 20 || l.dureeJours() > 15;
            List<Vehicule> VehiculesAreviser = service.VaReviser(rules);
            System.out.println("--- Liste à réviser ---");
            VehiculesAreviser.forEach(v -> System.out.println(v.afficher()));
        }

    }




