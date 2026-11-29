package rpg.test;

import java.util.Scanner;
import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;
import rpg.dominio.Pocao;

/** Exercício 38 — batalha interativa, com as "digitações" do jogador escritas numa String. */
public class BatalhaInterativaTest01 {
    static Heroi heroi() {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        return h;
    }

    static Monstro goblin() {
        Monstro m = new Monstro();
        new CadastroMonstro().cadastrar(m, "Goblin", 30, 6, 1, 20, 40);
        return m;
    }

    public static void main(String[] args) {
        Batalha batalha = new Batalha();
        Pocao pocao = new Pocao();
        pocao.nome = "Poção de Cura";
        pocao.pontosCura = 30;
        pocao.preco = 15;

        System.out.println("=== Cenário 1: atacar até vencer ===");
        Heroi h1 = heroi();
        Monstro m1 = goblin();
        boolean venceu = batalha.iniciarBatalha(h1, m1, pocao, new Scanner("1\n1\n1\n1\n"));
        Verificador.checar("Retorna true ao vencer", true, venceu);
        Verificador.checar("Recompensa NÃO é entregue aqui (ouro continua 30)", 30, h1.ouro);

        System.out.println("\n=== Cenário 2: fugir ===");
        Heroi h2 = heroi();
        Monstro m2 = goblin();
        Verificador.checar("Fuga retorna false", false, batalha.iniciarBatalha(h2, m2, pocao, new Scanner("3\n")));
        Verificador.checar("Sem contra-ataque ao fugir", 100, h2.vida);
        Verificador.checar("Sem recompensa", 30, h2.ouro);

        System.out.println("\n=== Cenário 3: poção com vida cheia (ação inválida, sem contra-ataque) ===");
        Heroi h3 = heroi();
        Monstro m3 = goblin();
        batalha.iniciarBatalha(h3, m3, pocao, new Scanner("2\n3\n"));
        Verificador.checar("Vida intacta: ação inválida não gera contra-ataque", 100, h3.vida);
        Verificador.checar("Poções intactas", 2, h3.inventario.quantidadePocoes);

        System.out.println("\n=== Cenário 4: ferido usa poção ===");
        Heroi h4 = heroi();
        h4.vida = 50;
        Monstro m4 = goblin();
        batalha.iniciarBatalha(h4, m4, pocao, new Scanner("2\n3\n"));
        // curou 50 -> 80, depois goblin contra-atacou 3 -> 77
        Verificador.checar("50 + 30 - 3 (contra-ataque)", 77, h4.vida);
        Verificador.checar("Gastou uma poção", 1, h4.inventario.quantidadePocoes);

        System.out.println("\n=== Cenário 5: entradas inválidas e inexistentes no meio da luta ===");
        Heroi h5 = heroi();
        Monstro m5 = goblin();
        batalha.iniciarBatalha(h5, m5, pocao, new Scanner("abc\n9\n3\n"));
        Verificador.checar("Nada aconteceu com o herói", 100, h5.vida);

        System.out.println("\n=== Cenário 6: herói perde ===");
        Heroi h6 = heroi();
        h6.vida = 3;
        Monstro m6 = goblin();
        Verificador.checar("Derrota retorna false", false,
                batalha.iniciarBatalha(h6, m6, pocao, new Scanner("1\n")));
        Verificador.checar("Herói morreu", false, h6.estaVivo());

        System.out.println("\n=== Cenário 7: entrada acabou no meio da batalha (não trava) ===");
        Heroi h7 = heroi();
        Verificador.checar("Retorna false", false, batalha.iniciarBatalha(h7, goblin(), pocao, new Scanner("")));

        Verificador.resumo();
    }
}
