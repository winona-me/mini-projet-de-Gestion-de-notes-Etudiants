package sn.adama.l2gl.model;


public class Enseignant extends Personne {

    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);

        if (numeroSomme == null || numeroSomme.trim().isEmpty()) {
            throw new IllegalArgumentException("Numero invalide.");
        }

        this.numeroSomme = numeroSomme;
    }

    @Override
    public String role() {
        return "ENSEIGNANT";
    }
}