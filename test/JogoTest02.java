package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

/** Exercício 10 — a classe Jogo guardando o herói. */
public class JogoTest02 {
    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 10, 3);

        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        jogo.heroi = heroi;
        jogo.emExecucao = false;

        System.out.println("Jogo: " + jogo.titulo);
        System.out.println("Personagem principal: " + jogo.heroi.nome);
    }
}
