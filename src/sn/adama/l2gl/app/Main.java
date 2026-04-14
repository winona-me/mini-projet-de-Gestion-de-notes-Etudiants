package sn.adama.l2gl.app;

import sn.adama.l2gl.model.*;
import sn.adama.l2gl.model.Module;

public class Main {

    public static void main(String[] args) {

        System.out.println(" HERITAGE");
        Personne p = new Etudiant("adama", "adama@mail.com", "2024-001");
        System.out.println(p.carte());

        System.out.println("\n MODULE ");
        Module m1 = new Module("JAVA101", "Programmation Java");
        System.out.println(m1.afficher());

        System.out.println("\n NOTE ");
        Note n1 = new Note((Etudiant)p, m1, 15);
        System.out.println("Mention: " + n1.mention());
        System.out.println("Validee: " + n1.estValidee());

        System.out.println("\n EQUALS NOTE ");
        Note n2 = new Note((Etudiant)p, m1, 12);
        System.out.println("Même identite ? " + n1.equals(n2));

        System.out.println("\n DUO ");
        Duo<Module, Double> duo1 = new Duo<>(m1, 15.0);
        System.out.println(duo1);

        System.out.println("\n TABLEAUX UTILS ");
        String[] tab = {"A", "B", "C"};
        System.out.println("Index de B: " + TableauxUtils.indexOf(tab, "B"));

        System.out.println("\n REGISTRE ");
        Registre<Etudiant> registre = new Registre<>(5);

        Etudiant e1 = new Etudiant("Rokhaya", "r@mail.com", "2024-001");
        Etudiant e2 = new Etudiant("Aminata", "A@mail.com", "2024-002");

        registre.ajouter(e1);
        registre.ajouter(e2);

        System.out.println("Taille registre: " + registre.taille());
        System.out.println("Recherche 2024-001: " +
                registre.chercherParId("2024-001").getNom());


    }
}