package com.example.filemanagement;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        System.out.println("TP 12 : Gestion des fichiers en Java");

        lireFichier();
    }

    public static void lireFichier() {
        try {
            FileReader fr = new FileReader("data/employees.txt");
            BufferedReader br = new BufferedReader(fr);

            String ligne;

            while ((ligne = br.readLine()) != null) {
                System.out.println(ligne);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
