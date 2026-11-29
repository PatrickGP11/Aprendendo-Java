package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Loja;
import rpg.dominio.Pocao;

/** Exercícios 28, 29 e 45 — loja de poções e armas. */
public class LojaTest01 {
    static Heroi heroiComOuro(int ouro) {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        h.ouro = ouro;
        return h;
    }

    static Pocao pocao(int preco) {
        Pocao p = new Pocao();
        p.nome = "Poção de Cura";
        p.pontosCura = 30;
        p.preco = preco;
        return p;
    }

    static Arma arma(String nome, int bonus, int preco) {
        Arma a = new Arma();
        a.nome = nome;
        a.bonusAtaque = bonus;
        a.preco = preco;
        return a;
    }

    public static void main(String[] args) {
        Loja loja = new Loja();

        System.out.println("=== Exercício 28: comprar poção ===");
        Heroi h = heroiComOuro(30);
        Verificador.checar("Compra com ouro suficiente", true, loja.comprarPocao(h, pocao(15)));
        Verificador.checar("Ouro: 30 - 15", 15, h.ouro);
        Verificador.checar("Inventário: 2 + 1 poções", 3, h.inventario.quantidadePocoes);
        Verificador.checar("Compra com ouro insuficiente", false, loja.comprarPocao(h, pocao(100)));
        Verificador.checar("Ouro não mudou", 15, h.ouro);
        Verificador.checar("Poções não mudaram", 3, h.inventario.quantidadePocoes);
        Verificador.checar("Ouro exatamente igual ao preço é suficiente", true, loja.comprarPocao(h, pocao(15)));
        Verificador.checar("Ouro vai a zero (nunca negativo)", 0, h.ouro);
        Verificador.checar("Preço inválido (negativo)", false, loja.comprarPocao(h, pocao(-10)));
        Verificador.checar("Ouro continua 0 após preço inválido", 0, h.ouro);
        Verificador.checar("Poção null", false, loja.comprarPocao(h, null));

        System.out.println("\n=== Exercício 29: comprar e equipar arma ===");
        Heroi h2 = heroiComOuro(100);
        System.out.println("Ataque total ANTES: " + h2.calcularAtaqueTotal());
        Verificador.checar("Ataque antes da compra", 10, h2.calcularAtaqueTotal());
        Verificador.checar("Compra da Espada de Ferro", true, loja.comprarArma(h2, arma("Espada de Ferro", 8, 60)));
        System.out.println("Ataque total DEPOIS: " + h2.calcularAtaqueTotal());
        Verificador.checar("Ataque depois da compra: 10 + 8", 18, h2.calcularAtaqueTotal());
        Verificador.checar("Ouro: 100 - 60", 40, h2.ouro);
        Verificador.checar("Arma equipada", "Espada de Ferro", h2.inventario.armaEquipada.nome);
        Verificador.checar("Arma cara demais", false, loja.comprarArma(h2, arma("Espada de Aço", 14, 120)));
        Verificador.checar("Ouro intacto", 40, h2.ouro);
        Verificador.checar("Arma continua a mesma", "Espada de Ferro", h2.inventario.armaEquipada.nome);
        Verificador.checar("Preço inválido de arma", false, loja.comprarArma(h2, arma("Estranha", 5, -1)));

        Verificador.resumo();
    }
}
