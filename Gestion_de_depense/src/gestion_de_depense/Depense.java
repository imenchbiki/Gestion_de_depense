/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_de_depense;

public class Depense {
    private static int compteur = 1;
    private int ID;
    private String Description;
    private double Montant;
    private String Date;
    private String Categorie;

    public Depense(String description, double montant, String date, String categorie) {
        this.ID = compteur++;
        this.Description = description;
        this.Montant = montant;
        this.Date = date;
        this.Categorie = categorie;
    }

    public int getId() { return ID; }
    public String getDescription() { return Description; }
    public double getMontant() { return Montant; }
    public String getDate() { return Date; }
    public String getCategorie() { return Categorie; }
    public void setDescription(String description) { this.Description = description; }
    public void setMontant(double montant) { this.Montant = montant; }
    public void setDate(String date) { this.Date = date; }
    public void setCategorie(String categorie) { this.Categorie = categorie; }
    
}

