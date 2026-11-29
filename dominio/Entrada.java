package rpg.dominio;

import java.util.Scanner;

/**
 * Exercício 42 — Leitura segura de números digitados.
 * Centraliza o try-catch para que Jogo e Batalha reaproveitem o mesmo código.
 */
public class Entrada {
    /** Valor devolvido quando não há mais nada para ler (fim da entrada). */
    public static final int ENTRADA_ENCERRADA = -999;

    public int lerInteiro(Scanner scanner) {
        while (true) {
            try {
                if (!scanner.hasNextLine()) {
                    return ENTRADA_ENCERRADA;
                }
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha); // "abc", "@" ou "" lançam NumberFormatException
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida! Digite apenas números: ");
            } catch (IllegalStateException e) {
                return ENTRADA_ENCERRADA; // Scanner já fechado
            }
        }
    }
}
