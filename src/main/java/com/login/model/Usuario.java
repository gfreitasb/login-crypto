package com.login.model;

public class Usuario {

    private String username;
    private String senhaHash;

    public Usuario(String username, String senhaHash) {
        this.username = username;
        this.senhaHash = senhaHash;
    }

    public String getUsername() {
        return username;
    }

    public String getSenhaHash() {
        return senhaHash;
    }
}