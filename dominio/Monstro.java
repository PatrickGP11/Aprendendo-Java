package rpg.dominio;

/**
 * Exercícios 4, 12, 15, 17 e 20 — O inimigo.
 *
 * Além dos atributos pedidos, há dois extras que resolvem problemas reais:
 *  - vidaMaxima: permite restaurar a vida do monstro se o herói fugir
 *    (senão o jogador poderia "bater e fugir" até vencer sem risco).
 *  - recompensaEntregue: impede receber a recompensa duas vezes (exercício 30).
 */
public class Monstro {
    public String nome;
    public int vida;
    public int vidaMaxima;
    public int ataque;
    public int defesa;
    public int ouroRecompensa;
    public int experienciaRecompensa;
    public boolean recompensaEntregue;

    /** Exercício 12 — true quando vida > 0. */
    public boolean estaVivo() {
        return this.vida > 0;
    }

    /** Exercício 15 — dano = ataque - defesa do herói; mínimo 1. */
    public int calcularDano(int defesaHeroi) {
        int dano = this.ataque - defesaHeroi;
        if (dano < 1) {
            dano = 1;
        }
        return dano;
    }

    /** Exercício 17 — mesma lógica do herói: dano negativo é ignorado e a vida nunca fica abaixo de zero. */
    public void receberDano(int dano) {
        if (dano < 0) {
            return;
        }
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    /** Usado quando o herói foge: o monstro volta ao normal. */
    public void restaurarVida() {
        if (this.vidaMaxima > 0) {
            this.vida = this.vidaMaxima;
        }
    }

    /** Exercício 20 — devolve (return) o texto; quem chama decide se imprime. */
    public String gerarResumo() {
        return this.nome + " | Vida: " + this.vida
                + " | Ataque: " + this.ataque
                + " | Defesa: " + this.defesa
                + " | Recompensa: " + this.ouroRecompensa + " de ouro e "
                + this.experienciaRecompensa + " de XP";
    }
}
