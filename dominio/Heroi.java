package rpg.dominio;

/**
 * Exercícios 2, 11, 13, 14, 16, 18, 19, 27, 30 e 31 — O herói.
 */
public class Heroi {
    public String nome;
    public int vida;
    public int vidaMaxima;
    public int ataque;
    public int defesa;
    public int nivel;
    public int experiencia;
    public int ouro;
    public Inventario inventario; // Exercício 8: atributo que referencia outro objeto

    /** Exercício 11. */
    public boolean estaVivo() {
        return this.vida > 0;
    }

    /**
     * Exercício 13 — ataque básico + bônus da arma (se houver).
     * Sem os testes "!= null" o programa lançaria NullPointerException
     * quando o herói não tivesse inventário ou arma.
     */
    public int calcularAtaqueTotal() {
        int total = this.ataque;
        if (this.inventario != null && this.inventario.armaEquipada != null) {
            total += this.inventario.armaEquipada.bonusAtaque;
        }
        return total;
    }

    /** Exercício 14 — ataque total - defesa do inimigo, com dano mínimo de 1. */
    public int calcularDano(int defesaInimigo) {
        int dano = calcularAtaqueTotal() - defesaInimigo; // reaproveita o exercício 13
        if (dano < 1) {
            dano = 1;
        }
        return dano;
    }

    /** Exercício 16 — altera o PRÓPRIO objeto (this). Dano negativo é ignorado; vida mínima = 0. */
    public void receberDano(int dano) {
        if (dano < 0) {
            return;
        }
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    /** Exercício 18 — cura positiva, sem ultrapassar vidaMaxima. */
    public void curar(int pontosDeCura) {
        if (pontosDeCura <= 0) {
            return;
        }
        this.vida += pontosDeCura;
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        }
    }

    /** Exercício 19 — RETORNA o texto (sem System.out.println). */
    public String gerarResumo() {
        return this.nome + " | Nível: " + this.nivel
                + " | Vida: " + this.vida + "/" + this.vidaMaxima
                + " | Ataque: " + calcularAtaqueTotal()
                + " | Defesa: " + this.defesa;
    }

    /**
     * Exercício 27 — usa uma poção. Retorna true só se realmente usou.
     * Falha (false) se: poção inválida, herói morto, sem poções, ou vida já completa.
     */
    public boolean usarPocao(Pocao pocao) {
        if (pocao == null || pocao.pontosCura <= 0) {
            return false;
        }
        if (!estaVivo()) {
            return false;
        }
        if (this.inventario == null || this.inventario.quantidadePocoes <= 0) {
            return false;
        }
        if (this.vida >= this.vidaMaxima) {
            return false; // não gasta poção à toa
        }
        curar(pocao.pontosCura);               // reaproveita o exercício 18
        this.inventario.quantidadePocoes--;    // só consome DEPOIS de curar
        return true;
    }

    /**
     * Exercício 30 — recebe ouro e XP de um monstro DERROTADO, uma única vez.
     * A flag recompensaEntregue, guardada no monstro, bloqueia o segundo recebimento.
     */
    public void receberRecompensa(Monstro monstro) {
        if (monstro == null || monstro.estaVivo() || monstro.recompensaEntregue) {
            return;
        }
        this.ouro += monstro.ouroRecompensa;
        this.experiencia += monstro.experienciaRecompensa;
        monstro.recompensaEntregue = true;
    }

    /**
     * Exercício 31 — sobe de nível enquanto houver XP suficiente (nivel * 100).
     * Cada nível: +3 ataque, +10 vida máxima, vida cheia, e o XP gasto é descontado.
     * O while (e não if) permite subir vários níveis de uma vez.
     */
    public void verificarSubidaDeNivel() {
        if (this.nivel < 1) {
            this.nivel = 1; // proteção: com nível 0 o custo seria 0 e o laço nunca terminaria
        }
        while (this.experiencia >= this.nivel * 100) {
            this.experiencia -= this.nivel * 100;
            this.nivel++;
            this.ataque += 3;
            this.vidaMaxima += 10;
            this.vida = this.vidaMaxima;
        }
    }
}
