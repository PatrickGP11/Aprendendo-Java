package rpg.test;

import rpg.dominio.Monstro;

/** Exercício 5 — os três primeiros inimigos. */
public class MonstroTest01 {
    public static void main(String[] args) {
        Monstro goblin = criar("Goblin", 30, 6, 1, 20, 40);
        Monstro esqueleto = criar("Esqueleto", 45, 9, 2, 40, 70);
        Monstro guardiao = criar("Guardião Sombrio", 75, 12, 3, 100, 150);

        imprimir(goblin);
        imprimir(esqueleto);
        imprimir(guardiao);
    }

    private static Monstro criar(String nome, int vida, int ataque, int defesa, int ouro, int xp) {
        Monstro m = new Monstro();
        m.nome = nome;
        m.vida = vida;
        m.ataque = ataque;
        m.defesa = defesa;
        m.ouroRecompensa = ouro;
        m.experienciaRecompensa = xp;
        return m;
    }

    private static void imprimir(Monstro m) {
        System.out.println(m.nome + " | Vida: " + m.vida + " | Ataque: " + m.ataque + " | Defesa: " + m.defesa
                + " | Ouro: " + m.ouroRecompensa + " | XP: " + m.experienciaRecompensa);
    }
}
