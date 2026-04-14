package sn.adama.l2gl.model;

import java.util.Objects;


public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {

        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant ne peut pas etre null.");
        }

        if (module == null) {
            throw new IllegalArgumentException("Module ne peut pas etre null.");
        }

        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit etre entre 0 et 20.");
        }

        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit rester entre 0 et 20.");
        }
        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {
        if (valeur < 10) return "Ajourne";
        if (valeur < 12) return "Passable";
        if (valeur < 14) return "Assez bien";
        if (valeur < 16) return "Bien";
        return "Tres bien";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Note)) return false;
        Note note = (Note) o;

        return Objects.equals(etudiant.getMatricule(), note.etudiant.getMatricule())
                && Objects.equals(module.getCode(), note.module.getCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), module.getCode());
    }
}