package tn.esprit.gestionemploye;

import java.util.*;

public class AffectationHashMap {
    // Instruction 1 :
    private final Map<Employe, Departement> map;

    public AffectationHashMap() {
        this.map = new HashMap<>(); // non triée comme demandé
    }

    // Instruction 2 :
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        map.put(e, d);
    }

    // Instruction 3 :
    public void afficherEmployesEtDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucune affectation.");
            return;
        }
        System.out.println("Liste des affectations (Employe -> Departement) :");
        map.forEach((employe, departement) ->
                System.out.println(employe + " => " + departement));
    }

    // Instruction 4 :
    public boolean supprimerEmploye(Employe e) {
        return map.remove(e) != null;
    }

    // Instruction 5 :
    public boolean supprimerEmployeEtDepartement(Employe e, Departement d) {
        // Supprimer seulement si la paire exacte existe
        if (map.containsKey(e) && Objects.equals(map.get(e), d)) {
            map.remove(e);
            return true;
        }
        return false;
    }

    // Instruction 6 :
    public void afficherEmployes() {
        if (map.isEmpty()) {
            System.out.println("Aucun employe affecté.");
            return;
        }
        System.out.println("Employés :");
        map.keySet().forEach(System.out::println);
    }

    // Instruction 7 :
    public void afficherDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucun département enregistré.");
            return;
        }
        System.out.println("Départements (uniques) :");

        Set<Departement> depts = new HashSet<>(map.values());
        depts.forEach(System.out::println);
    }

    // Instruction 8 :
    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }

    // Instruction 9 :
    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }

    // Instruction 10 :
    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> sorted = new TreeMap<>();
        sorted.putAll(map); // utilise l'ordre naturel de Employe (compareTo)
        return sorted;
    }


    public Map<Employe, Departement> getMap() {
        return Collections.unmodifiableMap(map);
    }
}
