package sn.adama.l2gl.model;

public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas etre null ou vide.");
        }

        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide.");
        }

        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public abstract String role();

    public String identite() {
        return nom +  email;
    }

    public final String carte() {
        return "ROLE: " + role() + "\n"
                + "IDENTITE: " + identite() + "\n"
                + "CONTACT: " + email;
    }
}