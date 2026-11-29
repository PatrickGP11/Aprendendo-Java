package rpg.test;

import java.util.Scanner;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

/** Exercícios 36 e 42 — lerOpcao com entradas inválidas, usando um Scanner "de mentira". */
public class EntradaTest01 {
    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 10, 3);
        Jogo jogo = new Jogo();
        jogo.configurar(heroi, jogo.criarFases());

        System.out.println("=== Exercício 42: lerOpcao ===");
        // Cada linha simula o que o jogador digitaria + Enter
        Scanner valida = new Scanner("1\n");
        Verificador.checar("'1' é válido", 1, jogo.lerOpcao(valida));

        Scanner invalidaDepoisValida = new Scanner("abc\n@\n\n   \n2\n");
        System.out.println("(digitando 'abc', '@', vazio e espaços antes do 2)");
        Verificador.checar("'abc', '@', vazio e espaços são rejeitados; depois '2' passa", 2,
                jogo.lerOpcao(invalidaDepoisValida));

        Scanner numeroGrande = new Scanner("99999999999999\n3\n");
        Verificador.checar("Número gigante (estoura int) é rejeitado; depois '3'", 3, jogo.lerOpcao(numeroGrande));

        Scanner espacos = new Scanner("  4  \n");
        Verificador.checar("Espaços ao redor são aceitos", 4, jogo.lerOpcao(espacos));

        Scanner vazio = new Scanner("");
        Verificador.checar("Entrada acabou: não trava", -999, jogo.lerOpcao(vazio));

        System.out.println("\n=== '100': número válido, mas opção inexistente ===");
        Scanner cem = new Scanner("100\n");
        int opcao = jogo.lerOpcao(cem);
        Verificador.checar("lerOpcao devolve 100", 100, opcao);
        System.out.println("Executando a opção 100:");
        jogo.executarOpcao(opcao, new Scanner(""));
        Verificador.checar("O jogo continua em execução", true, jogo.emExecucao);

        System.out.println("\n=== Exercício 36: executarOpcao com switch ===");
        jogo.executarOpcao(1, new Scanner(""));
        jogo.executarOpcao(3, new Scanner(""));
        jogo.executarOpcao(5, new Scanner(""));
        Verificador.checar("Opção 5 encerra o jogo", false, jogo.emExecucao);

        Verificador.resumo();
    }
}
