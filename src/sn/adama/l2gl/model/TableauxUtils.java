package sn.adama.l2gl.model;

public class TableauxUtils {

    public static <T> int indexOf(T[] tab, T cible) {

        if (tab == null) {
            throw new IllegalArgumentException("Le tableau ne peut pas etre null.");
        }

        for (int i = 0; i < tab.length; i++) {

            if ((cible == null && tab[i] == null) || (tab[i] != null && tab[i].equals(cible))) {
                return i;
            } 
        }

        return -1;
    }
}