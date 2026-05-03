/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_de_depense;

import java.util.ArrayList;

public class DepenseManager {
    private static ArrayList<Depense> listeDepenses = new ArrayList<>();

    public static void ajouterDepense(Depense d) {
        listeDepenses.add(d);
    }

    public static ArrayList<Depense> getDepenses() {
        return listeDepenses;
    }

    public static void supprimerDepense(int ID) {
    listeDepenses.removeIf(d -> d.getId() == ID);
}

}

