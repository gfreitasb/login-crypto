package com.login;

import com.login.repository.UsuarioRepository;
import com.login.service.AuthService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UsuarioRepository repository = new UsuarioRepository();
        AuthService authService = new AuthService(repository);

        while (true) {

            System.out.println("\n===== SISTEMA DE LOGIN =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Login");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("Username: ");
                    String user = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    boolean cadastrado = authService.cadastrar(user, senha);

                    if (cadastrado) {
                        System.out.println("Usuário cadastrado com sucesso!");
                    } else {
                        System.out.println("Falha ao cadastrar. Verifique:");
                        System.out.println("- username: 3 a 20, apenas letras/números/ponto/underscore");
                        System.out.println("- senha: mínimo 8, com letra e número");
                        System.out.println("- username não pode existir já");
                    }

                case 2:
                    System.out.print("Username: ");
                    String loginUser = scanner.nextLine();

                    System.out.print("Senha: ");
                    String loginSenha = scanner.nextLine();

                    boolean sucesso = authService.login(loginUser, loginSenha);

                    if (sucesso) {
                        System.out.println("Login realizado com sucesso!");
                    } else {
                        System.out.println("Usuário ou senha incorretos!");
                    }
                    break;

                case 3:
                    System.out.println("Encerrando...");
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}