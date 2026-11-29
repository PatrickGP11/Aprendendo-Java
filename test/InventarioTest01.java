package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.Heroi;
import rpg.dominio.Inventario;

/** Exercício 8 — um atributo que é referência para outro objeto. */
public class InventarioTest01 {
    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        heroi.nome = "Arthur";

        Inventario inventario = new Inventario();
        Arma espada = new Arma();
        espada.nome = "Espada de Ferro";
        espada.bonusAtaque = 8;
        espada.preco = 60;

        inventario.armaEquipada = espada;
        inventario.quantidadePocoes = 3;
        heroi.inventario = inventario; // associa o inventário ao herói

        System.out.println("Arma equipada: " + heroi.inventario.armaEquipada.nome);
        System.out.println("Poções: " + heroi.inventario.quantidadePocoes);

        // As duas variáveis apontam para o MESMO objeto:
        inventario.quantidadePocoes = 5;
        System.out.println("Depois de mudar pela variável 'inventario', o herói vê: "
                + heroi.inventario.quantidadePocoes + " poções");
    }
}
