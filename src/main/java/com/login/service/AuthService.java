package com.login.service;

import com.login.model.Usuario;
import com.login.repository.UsuarioRepository;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final UsuarioRepository repository;

    public AuthService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public boolean cadastrar(String username, String senha) {
        username = normalizarUsername(username);

        if (!isUsernameValido(username) || !isSenhaValida(senha)) {
            return false;
        }

        if (repository.buscarPorUsername(username) != null) {
            return false; // usuário duplicado
        }

        String hash = BCrypt.hashpw(senha, BCrypt.gensalt());
        repository.salvar(new Usuario(username, hash));
        return true;
    }

    public boolean login(String username, String senha) {
        username = normalizarUsername(username);

        if (!isUsernameValido(username) || senha == null) {
            return false;
        }

        Usuario usuario = repository.buscarPorUsername(username);
        if (usuario == null) return false;

        return BCrypt.checkpw(senha, usuario.getSenhaHash());
    }

    private String normalizarUsername(String username) {
        return username == null ? null : username.trim().toLowerCase();
    }

    private boolean isUsernameValido(String username) {
        if (username == null) return false;
        if (username.length() < 3 || username.length() > 20) return false;
        // letras, números, ponto e underscore
        return username.matches("[a-z0-9._]+");
    }

    private boolean isSenhaValida(String senha) {
        if (senha == null) return false;
        if (senha.length() < 8) return false;
        // pelo menos 1 letra e 1 número
        boolean temLetra = senha.matches(".*[A-Za-z].*");
        boolean temNumero = senha.matches(".*\\d.*");
        return temLetra && temNumero;
    }
}