package rpg.test;

import java.util.Scanner;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

/**
 * Exercícios 1 e 50 — Ponto de entrada do RPG completo.
 * Execute esta classe para JOGAR.
 */
public class JogoTest01 {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao RPG: A Jornada de Eldoria!");

        Scanner scanner = new Scanner(System.in);
        Heroi heroi = new Heroi();
        CadastroHeroi cadastro = new CadastroHeroi();

        // Repete até o nome ser válido (o cadastro recusa nome vazio)
        boolean cadastrado = false;
        while (!cadastrado) {
            System.out.print("Informe o nome do seu herói: ");
            if (!scanner.hasNextLine()) {
                System.out.println("\nEntrada encerrada.");
                return;
            }
            String nome = scanner.nextLine();
            cadastrado = cadastro.cadastrar(heroi, nome, 100, 10, 3);
        }

        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        jogo.configurar(heroi, jogo.criarFases());
        jogo.iniciar(scanner);
        scanner.close();
    }
}
