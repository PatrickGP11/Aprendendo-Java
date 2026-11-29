package rpg.test;

import rpg.dominio.Heroi;

/** Exercício 3 — dois objetos da mesma classe, cada um com seus próprios atributos. */
public class HeroiTest01 {
    public static void main(String[] args) {
        Heroi arthur = new Heroi();
        arthur.nome = "Arthur";
        arthur.vida = 100;
        arthur.vidaMaxima = 100;
        arthur.ataque = 15;
        arthur.defesa = 5;
        arthur.nivel = 1;
        arthur.experiencia = 0;
        arthur.ouro = 30;

        Heroi luna = new Heroi();
        luna.nome = "Luna";
        luna.vida = 80;
        luna.vidaMaxima = 80;
        luna.ataque = 20;
        luna.defesa = 3;
        luna.nivel = 1;
        luna.experiencia = 0;
        luna.ouro = 30;

        imprimir(arthur);
        imprimir(luna);

        // Alterar um não afeta o outro
        arthur.vida = 50;
        System.out.println("Depois de mudar a vida do Arthur -> Arthur: " + arthur.vida + " | Luna: " + luna.vida);
    }

    private static void imprimir(Heroi h) {
        System.out.println("Nome: " + h.nome + " | Vida: " + h.vida + "/" + h.vidaMaxima
                + " | Ataque: " + h.ataque + " | Defesa: " + h.defesa + " | Nível: " + h.nivel
                + " | XP: " + h.experiencia + " | Ouro: " + h.ouro);
    }
}
