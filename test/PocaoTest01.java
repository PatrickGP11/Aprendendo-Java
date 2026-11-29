package rpg.test;

import rpg.dominio.Heroi;
import rpg.dominio.Inventario;
import rpg.dominio.Pocao;

/** Exercícios 7, 27 e 44 — criação, uso e cenários da poção. */
public class PocaoTest01 {

    static Pocao criarPocao(String nome, int cura, int preco) {
        Pocao p = new Pocao();
        p.nome = nome;
        p.pontosCura = cura;
        p.preco = preco;
        return p;
    }

    static Heroi criarHeroi(int vida, int vidaMaxima, int pocoes) {
        Heroi h = new Heroi();
        h.nome = "Arthur";
        h.vida = vida;
        h.vidaMaxima = vidaMaxima;
        h.inventario = new Inventario();
        h.inventario.quantidadePocoes = pocoes;
        return h;
    }

    public static void main(String[] args) {
        System.out.println("=== Exercício 7: criando poções ===");
        Pocao pequena = criarPocao("Poção Pequena", 20, 10);
        Pocao grande = criarPocao("Poção Grande", 50, 30);
        System.out.println(pequena.nome + " | cura " + pequena.pontosCura + " | " + pequena.preco + " de ouro");
        System.out.println(grande.nome + " | cura " + grande.pontosCura + " | " + grande.preco + " de ouro");

        System.out.println("\n=== Exercícios 27 e 44: cenários ===");

        Heroi ferido = criarHeroi(40, 100, 2);
        boolean usou = ferido.usarPocao(pequena);
        Verificador.checar("Herói ferido com poção: retorna true", true, usou);
        Verificador.checar("Herói ferido com poção: vida 40 -> 60", 60, ferido.vida);
        Verificador.checar("Herói ferido com poção: sobra 1 poção", 1, ferido.inventario.quantidadePocoes);

        Heroi cheio = criarHeroi(100, 100, 2);
        Verificador.checar("Vida completa: não usa", false, cheio.usarPocao(pequena));
        Verificador.checar("Vida completa: poções intactas", 2, cheio.inventario.quantidadePocoes);

        Heroi semPocao = criarHeroi(40, 100, 0);
        Verificador.checar("Zero poções: não usa", false, semPocao.usarPocao(pequena));
        Verificador.checar("Zero poções: vida intacta", 40, semPocao.vida);

        Heroi quaseCheio = criarHeroi(90, 100, 1);
        quaseCheio.usarPocao(grande);
        Verificador.checar("Cura maior que a vida faltante: respeita o máximo", 100, quaseCheio.vida);

        Heroi invalida = criarHeroi(40, 100, 2);
        Pocao pocaoRuim = criarPocao("Poção Quebrada", -10, 5);
        Verificador.checar("Cura inválida: não usa", false, invalida.usarPocao(pocaoRuim));
        Verificador.checar("Cura inválida: vida intacta", 40, invalida.vida);
        invalida.curar(-30);
        Verificador.checar("curar(-30): vida intacta", 40, invalida.vida);
        invalida.curar(0);
        Verificador.checar("curar(0): vida intacta", 40, invalida.vida);

        Heroi semInventario = new Heroi();
        semInventario.vida = 10;
        semInventario.vidaMaxima = 100;
        Verificador.checar("Sem inventário: não lança erro e retorna false", false, semInventario.usarPocao(pequena));

        Verificador.resumo();
    }
}
