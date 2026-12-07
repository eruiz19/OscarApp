package com.oscarapp.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// A Classe genera cinco hashes diferentes para a mesma senha, para que seja possível utilizar em diferentes usuários
public class PasswordGenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        String senha = "ender123";

        for (int i = 1; i <= 5; i++) {

            String hash = passwordEncoder.encode(senha);

            System.out.println(
                "usuario" + i + ": " + hash
            );
        }
    }
    
}
