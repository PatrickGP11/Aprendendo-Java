package rpg.test;

import rpg.dominio.CadastroMonstro;
import rpg.dominio.Monstro;

/** Exercícios 12, 15, 17 e 20 — comportamentos do monstro. */
public class MonstroTest02 {
    public static void main(String[] args) {
        CadastroMonstro cadastro = new CadastroMonstro();
        Monstro goblin = new Monstro();
        cadastro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);
        Monstro esqueleto = new Monstro();
        cadastro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 70);
        Monstro guardiao = new Monstro();
        cadastro.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 150);

        System.out.println("=== Exercício 12: estaVivo ===");
        Monstro morto = new Monstro();
        morto.vida = 0;
        Verificador.checar("Goblin (30 de vida)", true, goblin.estaVivo());
        Verificador.checar("Monstro com 0 de vida", false, morto.estaVivo());

        System.out.println("\n=== Exercício 15: dano do monstro ===");
        Verificador.checar("Goblin (6) x defesa 1", 5, goblin.calcularDano(1));
        Verificador.checar("Goblin (6) x defesa 5", 1, goblin.calcularDano(5));
        Verificador.checar("Goblin (6) x defesa 50 = mínimo 1", 1, goblin.calcularDano(50));
        Verificador.checar("Guardião (12) x defesa 3", 9, guardiao.calcularDano(3));

        System.out.println("\n=== Exercício 17: receberDano até zerar ===");
        Monstro alvo = new Monstro();
        cadastro.cadastrar(alvo, "Alvo", 30, 5, 0, 0, 0);
        int ataques = 0;
        while (alvo.estaVivo()) {
            alvo.receberDano(8);
            ataques++;
            System.out.println("Ataque " + ataques + ": vida do alvo = " + alvo.vida);
        }
        Verificador.checar("Vida final é exatamente 0 (nunca negativa)", 0, alvo.vida);
        Verificador.checar("Precisou de 4 ataques de 8", 4, ataques);
        Verificador.checar("estaVivo() após zerar", false, alvo.estaVivo());

        System.out.println("\n=== Exercício 20: gerarResumo ===");
        System.out.println(goblin.gerarResumo());
        System.out.println(esqueleto.gerarResumo());
        System.out.println(guardiao.gerarResumo());

        Verificador.resumo();
    }
}
