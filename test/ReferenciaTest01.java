package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

/** Exercício 46 — objetos são passados por referência. */
public class ReferenciaTest01 {

    /** Para comparar: com int (primitivo) é passada uma CÓPIA do valor. */
    static void tentarMudarInt(int numero) {
        numero = 999;
    }

    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 10, 3);
        Monstro goblin = new Monstro();
        new CadastroMonstro().cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);
        Batalha batalha = new Batalha();

        System.out.println("Vida do monstro ANTES: " + goblin.vida);
        batalha.atacarComHeroi(heroi, goblin); // a alteração acontece DENTRO de outro método...
        System.out.println("Vida do monstro DEPOIS: " + goblin.vida);
        Verificador.checar("...mas o objeto original foi alterado (30 - 9)", 21, goblin.vida);

        System.out.println("\n--- Duas variáveis, um único objeto ---");
        Monstro apelido = goblin; // NÃO cria cópia: copia a referência
        apelido.vida = 5;
        Verificador.checar("goblin.vida enxerga a mudança feita via 'apelido'", 5, goblin.vida);
        Verificador.checar("As duas variáveis apontam para o mesmo objeto", true, apelido == goblin);

        System.out.println("\n--- Primitivo é diferente: passa-se uma cópia ---");
        int numero = 10;
        tentarMudarInt(numero);
        Verificador.checar("int original não mudou", 10, numero);

        System.out.println("\n--- Objeto novo é outro objeto ---");
        Monstro outro = new Monstro();
        new CadastroMonstro().cadastrar(outro, "Goblin", 30, 6, 1, 20, 40);
        Verificador.checar("Mesmos dados, mas objetos diferentes (==)", false, outro == goblin);

        Verificador.resumo();
    }
}
