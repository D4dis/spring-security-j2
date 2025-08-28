package com.example.tp2_a;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@SpringBootApplication
public class Tp2AApplication {

    public static void main(String[] args) {
//        SpringApplication.run(Tp2AApplication.class, args);
        // Partie 1
        String[] prenoms = {"Angeline", "Cyril", "Dmitry", "Julien", "Laurence", "Matthieu", "Nuno", "Robin", "Sandrine", "Sarah", "Tommy"};

        try {
            for (String prenom : prenoms) {
                System.out.println(prenom + " : " + getHash(prenom));
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }

        // Partie 3
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String totohashed1 = encoder.encode("toto");
        System.out.println("Hash 1 de toto : " + totohashed1);
        String totohashed2 = encoder.encode("toto");
        System.out.println("Hash 2 de 'toto': " + totohashed2);
        String totohaseh = encoder.encode("toto");
        String newotohaseh = encoder.encode("toto");
        System.out.println(encoder.matches("toto", totohaseh));
        System.out.println(encoder.matches("toto", newotohaseh));

    }

    public static String getHash(String input) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        String hex = HexFormat.of().formatHex(hash);
        return (hex);
    }

}
