package rpg.dominio;

/**
 * Exercícios 28 e 29 — Loja. Não imprime nada: devolve true/false e deixa
 * quem chama (o Jogo) decidir a mensagem. Assim o método é fácil de testar.
 * Regra de ouro: o ouro do herói nunca fica negativo, pois só desconta se tiver saldo.
 */
public class Loja {

    public boolean comprarPocao(Heroi heroi, Pocao pocao) {
        if (heroi == null || pocao == null || pocao.preco < 0) {
            return false;
        }
        if (heroi.ouro < pocao.preco) {
            return false;
        }
        if (heroi.inventario == null) {
            heroi.inventario = new Inventario();
        }
        heroi.ouro -= pocao.preco;
        heroi.inventario.quantidadePocoes++;
        return true;
    }

    public boolean comprarArma(Heroi heroi, Arma arma) {
        if (heroi == null || arma == null || arma.preco < 0) {
            return false;
        }
        if (heroi.ouro < arma.preco) {
            return false;
        }
        if (heroi.inventario == null) {
            heroi.inventario = new Inventario();
        }
        heroi.ouro -= arma.preco;
        heroi.inventario.armaEquipada = arma; // equipa a nova arma
        return true;
    }
}
