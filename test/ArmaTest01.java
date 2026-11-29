package rpg.test;

import rpg.dominio.Arma;

/** Exercício 6. */
public class ArmaTest01 {
    public static void main(String[] args) {
        Arma madeira = new Arma();
        madeira.nome = "Espada de Madeira";
        madeira.bonusAtaque = 2;
        madeira.preco = 20;

        Arma ferro = new Arma();
        ferro.nome = "Espada de Ferro";
        ferro.bonusAtaque = 8;
        ferro.preco = 60;

        System.out.println(madeira.nome + " | +" + madeira.bonusAtaque + " ataque | " + madeira.preco + " de ouro");
        System.out.println(ferro.nome + " | +" + ferro.bonusAtaque + " ataque | " + ferro.preco + " de ouro");
    }
}
