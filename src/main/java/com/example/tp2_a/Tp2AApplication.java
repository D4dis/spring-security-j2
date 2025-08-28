package com.example.tp2_a;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Base64;
import java.util.Date;

@SpringBootApplication
public class Tp2AApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp2AApplication.class, args);
        String secretKey = "maSuperCleSecrete123maSuperCleSecrete123";
        String[] secretKeys = {"essayeDoncCetteChouetteCleSecreteOnVerraSiCaMarche", "maToutAutantChouetteCleSecreteQueJeChoisiCommeJeVeux"};
        String message = "Voici une chaîne à signer";
        String[] jwts = {
                "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGVtcGxlIiwibWVzc2FnZSI6IlZvaWNpIHVuZSBjaGHDrm5lIMOgIHNpZ25lciIsImlhdCI6MTc0NDgzMTMxNX0.VIBNB1C1j93PUDrbmFJwbJXXbTYNPwEGJbkEQHVZoYg",

                "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGVtcGxlIiwibWVzc2FnZSI6IlZvaWNpIHVuZSBjaGHDrm5lIMOgIHNpZ25lciIsImlhdCI6MTc0NDgzMTYwNn0.UZ6IO0Wvrnd4NP63diYjyvkNFNWI1NfDGP9lpfJyJSE",

                "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGVtcGxlIiwibWVzc2FnZSI6IlZvaWNpIHVuZSBjaGHDrm5lIMOgIHRpZ25lciIsImlhdCI6MTc0NDgzMTY0NX0.5vpcu1T7DmXDuoCBLhBJAQGE3HpNUO41-Tr0rkGrDY0",

                "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGVtcGxlIiwibWVzc2FnZSI6IlZvaWNpIHVuZSBjaGHDrm5lIMOgIHNpZ25lciIsImlhdCI6MTc0NDgzMTY3OH0.NXvOGwyMKQ9tK2z5dR6ER5tbf2plLlkxgJnCQ0lI13g"
        };
        String jwt1 = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJKZSBuZSBzYWlzIHBhcyIsIm1lc3NhZ2UiOiLDoCBtb2kgbcOqbWUiLCJtZXNzYWdlLWNhY2jDqSI6InRyYXZhaWxsZSwgw6dhIGZpbml0IHRvdWpvdXJzIHBhciBwYXllciIsImxodW1vdXIiOiJjJ2VzdCBpbXBvcnRhbnQiLCJpYXQiOjE3NDQ4MzE5MTV9.wdaFguIzdkNKgVaYmSg5jHgYCDenufwjlJEL7T42fLA";

        String jwt = Jwts.builder()
                .setSubject("exemple")
                .claim("message", message)
                .setIssuedAt(new Date())
                .signWith(SignatureAlgorithm.HS256, secretKey.getBytes())
                .compact();
        System.out.println("JWT : " + jwt);

        Claims claim = Jwts.parser()
                .setSigningKey(secretKey.getBytes())
                .parseClaimsJws(jwt)
                .getBody();
        System.out.println("Message extrait du jwt : " + claim.get("message"));

        for (int i = 0; i < jwts.length; i++) {
            try {
                Claims claims = Jwts.parser()
                        .setSigningKey(secretKey.getBytes())
                        .parseClaimsJws(jwts[i])
                        .getBody();
                System.out.println("JWT " + (i + 1) + " VALIDE - Message : " + claims.get("message"));
            } catch (Exception e) {
                System.out.println("JWT " + (i + 1) + " INVALIDE - Erreur : " + e.getMessage());
            }
        }
        for (String key : secretKeys) {
            try {
                Claims claim1 = Jwts.parser()
                        .setSigningKey(key.getBytes())
                        .parseClaimsJws(jwt1)
                        .getBody();
                System.out.println("Clé VALIDE: " + key);
                System.out.println("Subject: " + claim1.getSubject());
                System.out.println("Autres messages : " + new String(Base64.getDecoder().decode(jwt1.split("\\.")[1])));
            } catch (SignatureException e) {
                System.out.println("Clé invalide : " + key);
            } catch (Exception e) {
                System.out.println("Erreur avec : " + key + " - " + e.getMessage());
            }
        }

    }

}
