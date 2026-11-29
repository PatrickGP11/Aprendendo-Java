package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.ImpressoraRPG;
import rpg.dominio.Monstro;

/** Exercícios 21 e 41 — a mesma impressora para vários objetos. */
public class ImpressoraTest01 {
    public static void main(String[] args) {
        ImpressoraRPG impressora = new ImpressoraRPG();
        CadastroHeroi cadastroHeroi = new CadastroHeroi();
        CadastroMonstro cadastroMonstro = new CadastroMonstro();

        Heroi arthur = new Heroi();
        cadastroHeroi.cadastrar(arthur, "Arthur", 100, 15, 5);
        Heroi luna = new Heroi();
        cadastroHeroi.cadastrar(luna, "Luna", 80, 20, 3);
        Monstro goblin = new Monstro();
        cadastroMonstro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);
        Monstro esqueleto = new Monstro();
        cadastroMonstro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 70);

        System.out.println("=== Exercício 21 ===");
        impressora.imprimirHeroi(arthur);
        impressora.imprimirHeroi(luna);
        impressora.imprimirMonstro(goblin);
        impressora.imprimirMonstro(esqueleto);

        System.out.println("\n=== Exercício 41: inventário sem arma (não pode dar NullPointerException) ===");
        impressora.imprimirInventario(arthur);

        Arma espada = new Arma();
        espada.nome = "Espada de Ferro";
        espada.bonusAtaque = 8;
        arthur.inventario.armaEquipada = espada;
        System.out.println("\n--- Agora com arma equipada ---");
        impressora.imprimirInventario(arthur);

        System.out.println("\n--- Herói sem inventário (null) ---");
        Heroi semInventario = new Heroi();
        semInventario.nome = "Sem Nada";
        impressora.imprimirInventario(semInventario);
    }
}
