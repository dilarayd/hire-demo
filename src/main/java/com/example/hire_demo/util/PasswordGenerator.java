package com.example.hire_demo.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public static String encode(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    public static void main(String[] args) {
        System.out.println(encoder.encode("123456"));
    }
}
