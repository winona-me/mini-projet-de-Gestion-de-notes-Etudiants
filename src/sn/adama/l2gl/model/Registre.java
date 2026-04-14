package sn.adama.l2gl.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;


    public Registre(int capacite) {

        if (capacite <= 0) {
            throw new IllegalArgumentException("Capacite invalide.");
        }


        this.elements = (T[]) new Identifiable[capacite];
        this.taille = 0;
    }

    public void ajouter(T e) {

        if (e == null) {
            throw new IllegalArgumentException("Element null interdit.");
        }

        if (taille >= elements.length) {
            throw new IllegalStateException("Registre plein.");
        }


        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException("Doublon d'identite detecte.");
            }
        }

        elements[taille++] = e;
    }

    public T chercherParId(String id) {

        if (id == null) return null;

        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }

        return null;
    }

    public int taille() {
        return taille;
    }
}