package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.Heroi;
import rpg.dominio.Inventario;

/** Exercícios 11, 13, 14, 16, 18 e 19 — comportamentos do herói. */
public class HeroiTest02 {

    static Heroi criar(String nome, int vida, int ataque, int defesa) {
        Heroi h = new Heroi();
        h.nome = nome;
        h.vida = vida;
        h.vidaMaxima = 100;
        h.ataque = ataque;
        h.defesa = defesa;
        h.nivel = 1;
        return h;
    }

    public static void main(String[] args) {
        System.out.println("=== Exercício 11: estaVivo ===");
        Verificador.checar("Herói com 50 de vida", true, criar("A", 50, 10, 1).estaVivo());
        Verificador.checar("Herói com 0 de vida", false, criar("B", 0, 10, 1).estaVivo());

        System.out.println("\n=== Exercício 13: ataque total ===");
        Heroi comArma = criar("Arthur", 100, 15, 5);
        comArma.inventario = new Inventario();
        comArma.inventario.armaEquipada = new Arma();
        comArma.inventario.armaEquipada.bonusAtaque = 8;
        Heroi semArma = criar("Luna", 100, 20, 3);
        Verificador.checar("Com arma +8: 15 + 8", 23, comArma.calcularAtaqueTotal());
        Verificador.checar("Sem inventário: só o ataque básico", 20, semArma.calcularAtaqueTotal());
        semArma.inventario = new Inventario(); // inventário existe, mas sem arma
        Verificador.checar("Inventário sem arma: só o ataque básico", 20, semArma.calcularAtaqueTotal());

        System.out.println("\n=== Exercício 14: dano do herói ===");
        Heroi h15 = criar("H", 100, 15, 5);
        Verificador.checar("Ataque 15 x defesa 3 = 12", 12, h15.calcularDano(3));
        Verificador.checar("Ataque 15 x defesa 15 = mínimo 1", 1, h15.calcularDano(15));
        Verificador.checar("Ataque 15 x defesa 40 = mínimo 1", 1, h15.calcularDano(40));

        System.out.println("\n=== Exercício 16: receberDano ===");
        Heroi h = criar("Arthur", 100, 10, 3);
        System.out.println("Vida antes: " + h.vida);
        h.receberDano(30);
        System.out.println("Vida depois: " + h.vida);
        Verificador.checar("100 - 30", 70, h.vida);
        h.receberDano(-50);
        Verificador.checar("Dano negativo é ignorado", 70, h.vida);
        h.receberDano(500);
        Verificador.checar("Vida nunca fica abaixo de zero", 0, h.vida);

        System.out.println("\n=== Exercício 18: curar ===");
        Heroi c = criar("Arthur", 90, 10, 3);
        c.curar(20);
        Verificador.checar("90 + 20 não passa de 100", 100, c.vida);
        c.vida = 50;
        c.curar(25);
        Verificador.checar("50 + 25", 75, c.vida);
        c.curar(-10);
        Verificador.checar("Cura negativa é ignorada", 75, c.vida);

        System.out.println("\n=== Exercício 19: gerarResumo (retorna String) ===");
        String resumo = comArma.gerarResumo(); // guardamos o retorno numa variável...
        System.out.println(resumo);            // ...e só depois imprimimos
        Verificador.checar("Resumo contém o ataque total (23)", true, resumo.contains("Ataque: 23"));

        Verificador.resumo();
    }
}
