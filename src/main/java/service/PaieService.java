package service;

public class PaieService {
    public static final double PRIX_MATIERE = 2000; // DH, à adapter
    public static final double PRIX_HEURE = 150;    // DH, à adapter
    public static final double TAUX_RETENUE = 0.10; // à adapter

    public double brut(int nbMatieres) { return nbMatieres * PRIX_MATIERE; }
    public double net(int nbMatieres) { return brut(nbMatieres) * (1 - TAUX_RETENUE); }

    public double brutHeures(int heures) { return heures * PRIX_HEURE; }
    public double netHeures(int heures) { return brutHeures(heures) * (1 - TAUX_RETENUE); }
}