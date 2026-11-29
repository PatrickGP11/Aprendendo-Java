package rpg.test;

import java.util.Scanner;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Fase;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

/** Exercícios 32 a 37, 39 e 40 — fases, configuração, menu, loja e avanço de fase. */
public class JogoTest03 {
    static Heroi heroi() {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        return h;
    }

    public static void main(String[] args) {
        System.out.println("=== Exercícios 32 e 33: fases e configuração ===");
        Jogo jogo = new Jogo();
        Fase[] fases = jogo.criarFases();
        jogo.configurar(heroi(), fases);
        Verificador.checar("Três fases", 3, jogo.fases.length);
        Verificador.checar("Fase 1", "Floresta Sombria", jogo.fases[0].nome);
        Verificador.checar("Fase 2", "Caverna dos Ossos", jogo.fases[1].nome);
        Verificador.checar("Fase 3", "Castelo das Sombras", jogo.fases[2].nome);
        Verificador.checar("Começa na primeira fase (índice 0)", 0, jogo.indiceFaseAtual);
        Verificador.checar("emExecucao = true", true, jogo.emExecucao);

        System.out.println("\n=== Exercícios 34 e 35: boas-vindas e menu ===");
        jogo.exibirBoasVindas();
        jogo.exibirMenu();
        System.out.println();

        System.out.println("\n=== Exercício 39: loja e inventário por menu ===");
        // Compra poção (1), tenta arma de aço sem ouro (2 -> 3), compra madeira (2 -> 1), volta (3)
        Jogo j2 = new Jogo();
        j2.configurar(heroi(), j2.criarFases());
        j2.heroi.ouro = 40;
        j2.visitarLoja(new Scanner("1\n2\n3\n2\n1\n3\n"));
        System.out.println();
        Verificador.checar("Ouro: 40 - 15 (poção) - 20 (madeira)", 5, j2.heroi.ouro);
        Verificador.checar("Poções: 2 + 1", 3, j2.heroi.inventario.quantidadePocoes);
        Verificador.checar("Arma equipada", "Espada de Madeira", j2.heroi.inventario.armaEquipada.nome);
        j2.abrirInventario();

        System.out.println("\n=== Exercício 40: avançar de fase ===");
        Jogo j3 = new Jogo();
        j3.configurar(heroi(), j3.criarFases());
        j3.avancarFase(); // goblin vivo: não pode avançar
        Verificador.checar("Inimigo vivo: continua na fase 0", 0, j3.indiceFaseAtual);

        j3.fases[0].inimigo.vida = 0; // simula a vitória
        j3.avancarFase();
        Verificador.checar("Fase 1 concluída", true, j3.fases[0].concluida);
        Verificador.checar("Avançou para a fase 2", 1, j3.indiceFaseAtual);
        Verificador.checar("Ouro: 30 + 20", 50, j3.heroi.ouro);
        Verificador.checar("XP: 40", 40, j3.heroi.experiencia);

        int indice = j3.indiceFaseAtual;
        j3.indiceFaseAtual = 0; // força chamar de novo na fase já concluída
        j3.avancarFase();
        Verificador.checar("Fase concluída não repete recompensa (ouro 50)", 50, j3.heroi.ouro);
        j3.indiceFaseAtual = indice;

        j3.fases[1].inimigo.vida = 0;
        j3.avancarFase();
        Verificador.checar("XP 40 + 70 = 110 -> nível 2 (sobra 10)", 2, j3.heroi.nivel);
        Verificador.checar("XP restante", 10, j3.heroi.experiencia);

        j3.fases[2].inimigo.vida = 0;
        j3.avancarFase();
        Verificador.checar("Venceu a 3ª fase: chefe derrotado", true, j3.chefeDerrotado);

        System.out.println("\n=== Exercício 37: laço principal (ver status, inventário, entrada inválida, sair) ===");
        Jogo j4 = new Jogo();
        j4.configurar(heroi(), j4.criarFases());
        j4.iniciar(new Scanner("1\nabc\n3\n99\n5\n"));
        Verificador.checar("Jogo terminou", false, j4.emExecucao);

        Verificador.resumo();
    }
}
