package com.hendisantika.usermanagement;

public class Defaut {

    public int longueur() {
        String valeur = null;
        return valeur.length();
    }

    public void ignorer() {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
        }
    }
}