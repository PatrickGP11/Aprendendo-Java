package rpg.dominio;

import java.util.Scanner;

/** Exercícios 24, 25, 26, 30 e 38 — Toda a lógica de combate. */
public class Batalha {

    private Entrada entrada = new Entrada();

    /** Exercício 24. */
    public void atacarComHeroi(Heroi heroi, Monstro monstro) {
        if (!heroi.estaVivo() || !monstro.estaVivo()) {
            System.out.println("Ataque impossível: um dos combatentes já foi derrotado.");
            return;
        }
        int dano = heroi.calcularDano(monstro.defesa);
        monstro.receberDano(dano); // altera o objeto original (referência)
        System.out.println(heroi.nome + " ataca " + monstro.nome + " e causa " + dano + " de dano!");
    }

    /** Exercício 25. */
    public void atacarComMonstro(Monstro monstro, Heroi heroi) {
        if (!heroi.estaVivo() || !monstro.estaVivo()) {
            System.out.println("Contra-ataque impossível: um dos combatentes já foi derrotado.");
            return;
        }
        int dano = monstro.calcularDano(heroi.defesa);
        heroi.receberDano(dano);
        System.out.println(monstro.nome + " ataca " + heroi.nome + " e causa " + dano + " de dano!");
    }

    /** Exercício 26 — um turno completo. */
    public void executarTurno(Heroi heroi, Monstro monstro) {
        if (!heroi.estaVivo() || !monstro.estaVivo()) {
            System.out.println("O combate já terminou.");
            return;
        }
        atacarComHeroi(heroi, monstro);
        if (monstro.estaVivo()) {
            atacarComMonstro(monstro, heroi);
        }
        System.out.println("   >> " + heroi.nome + ": " + heroi.vida + "/" + heroi.vidaMaxima
                + " | " + monstro.nome + ": " + monstro.vida + "/" + monstro.vidaMaxima);
    }

    /**
     * Exercício 30 — entrega a recompensa SOMENTE se o herói venceu e ela ainda não foi entregue.
     * Retorna true se entregou agora.
     */
    public boolean concederRecompensa(Heroi heroi, Monstro monstro) {
        if (!heroi.estaVivo() || monstro.estaVivo() || monstro.recompensaEntregue) {
            return false;
        }
        heroi.receberRecompensa(monstro);
        System.out.println("Vitória! Você ganhou " + monstro.ouroRecompensa + " de ouro e "
                + monstro.experienciaRecompensa + " de experiência.");
        return true;
    }

    /** Combate automático até alguém cair (usa executarTurno em laço). Retorna true se o herói venceu. */
    public boolean lutarAteOFim(Heroi heroi, Monstro monstro) {
        while (heroi.estaVivo() && monstro.estaVivo()) {
            executarTurno(heroi, monstro);
        }
        boolean venceu = heroi.estaVivo();
        if (venceu) {
            concederRecompensa(heroi, monstro);
        }
        return venceu;
    }

    /**
     * Exercício 38 — batalha interativa. Retorna true APENAS se o herói vencer.
     * Não entrega a recompensa aqui: quem decide é o Jogo (avancarFase), uma única vez.
     */
    public boolean iniciarBatalha(Heroi heroi, Monstro monstro, Pocao pocao, Scanner scanner) {
        boolean fugiu = false;

        while (heroi.estaVivo() && monstro.estaVivo() && !fugiu) {
            System.out.println();
            System.out.println(heroi.nome + ": " + heroi.vida + "/" + heroi.vidaMaxima + " de vida"
                    + "  |  " + monstro.nome + ": " + monstro.vida + "/" + monstro.vidaMaxima + " de vida");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar poção");
            System.out.println("3 - Fugir");
            System.out.print("Escolha: ");

            int escolha = entrada.lerInteiro(scanner);
            boolean acaoValida = false; // só contra-ataca se o herói realmente agiu

            switch (escolha) {
                case 1:
                    atacarComHeroi(heroi, monstro);
                    acaoValida = true;
                    break;
                case 2:
                    if (heroi.usarPocao(pocao)) {
                        System.out.println(heroi.nome + " usou " + pocao.nome + " e recuperou vida!");
                        acaoValida = true;
                    } else if (heroi.inventario == null || heroi.inventario.quantidadePocoes <= 0) {
                        System.out.println("Você não tem poções!");
                    } else if (heroi.vida >= heroi.vidaMaxima) {
                        System.out.println("Sua vida já está completa!");
                    } else {
                        System.out.println("Não foi possível usar a poção.");
                    }
                    break;
                case 3:
                    System.out.println(heroi.nome + " fugiu da batalha! Nenhuma recompensa.");
                    fugiu = true;
                    break;
                case Entrada.ENTRADA_ENCERRADA:
                    System.out.println("\nEntrada encerrada. Fugindo da batalha...");
                    fugiu = true;
                    break;
                default:
                    System.out.println("Opção inexistente! Escolha 1, 2 ou 3.");
            }

            if (acaoValida && heroi.estaVivo() && monstro.estaVivo()) {
                atacarComMonstro(monstro, heroi);
            }
        }
        return heroi.estaVivo() && !monstro.estaVivo();
    }
}
