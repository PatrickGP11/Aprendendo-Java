package rpg.dominio;

import java.util.Scanner;

/**
 * Exercícios 10 e 32 a 40 — A classe que amarra tudo: menu, fases, loja e laço principal.
 */
public class Jogo {
    public String titulo;
    public Heroi heroi;
    public boolean emExecucao;

    public Fase[] fases;            // Exercício 32
    public int indiceFaseAtual;     // Exercício 32
    public boolean chefeDerrotado;

    // Colaboradores reaproveitados (evita repetir código)
    public Loja loja = new Loja();
    public Batalha batalha = new Batalha();
    public ImpressoraRPG impressora = new ImpressoraRPG();
    public Entrada entrada = new Entrada();

    // Produtos da loja
    public Pocao pocaoPadrao;
    public Arma[] armasDaLoja;

    /** Exercício 32 — cria as três fases com seus monstros. */
    public Fase[] criarFases() {
        CadastroMonstro cadastro = new CadastroMonstro();

        Monstro goblin = new Monstro();
        cadastro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);
        Monstro esqueleto = new Monstro();
        cadastro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 70);
        Monstro guardiao = new Monstro();
        cadastro.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 150);

        Fase f1 = new Fase();
        f1.nome = "Floresta Sombria";
        f1.inimigo = goblin;
        Fase f2 = new Fase();
        f2.nome = "Caverna dos Ossos";
        f2.inimigo = esqueleto;
        Fase f3 = new Fase();
        f3.nome = "Castelo das Sombras";
        f3.inimigo = guardiao;

        Fase[] lista = new Fase[3]; // array de 3 posições: índices 0, 1 e 2
        lista[0] = f1;
        lista[1] = f2;
        lista[2] = f3;
        return lista;
    }

    /** Exercício 33 — guarda as referências e prepara o início do jogo. */
    public void configurar(Heroi heroi, Fase[] fases) {
        this.heroi = heroi;
        this.fases = fases;
        this.indiceFaseAtual = 0;
        this.emExecucao = true;
        this.chefeDerrotado = false;
        if (this.titulo == null) {
            this.titulo = "RPG: A Jornada de Eldoria";
        }

        this.pocaoPadrao = new Pocao();
        this.pocaoPadrao.nome = "Poção de Cura";
        this.pocaoPadrao.pontosCura = 30;
        this.pocaoPadrao.preco = 15;

        Arma madeira = new Arma();
        madeira.nome = "Espada de Madeira";
        madeira.bonusAtaque = 2;
        madeira.preco = 20;
        Arma ferro = new Arma();
        ferro.nome = "Espada de Ferro";
        ferro.bonusAtaque = 8;
        ferro.preco = 60;
        Arma aco = new Arma();
        aco.nome = "Espada de Aço";
        aco.bonusAtaque = 14;
        aco.preco = 120;
        this.armasDaLoja = new Arma[]{madeira, ferro, aco};
    }

    /** Exercício 34. */
    public void exibirBoasVindas() {
        System.out.println("=====================================");
        System.out.println("   " + this.titulo);
        System.out.println("=====================================");
        System.out.println("Herói: " + this.heroi.nome);
        System.out.println();
        System.out.println("O Reino de Eldoria está sendo ameaçado por criaturas que invadiram");
        System.out.println("suas florestas, cavernas e castelo.");
        System.out.println("Seu objetivo: atravessar as três regiões e derrotar o Guardião Sombrio!");
        System.out.println();
    }

    /** Exercício 35 — só imprime o menu. */
    public void exibirMenu() {
        System.out.println();
        System.out.println("================================");
        System.out.println("       RPG - ELDORIA");
        System.out.println("================================");
        System.out.println();
        System.out.println("1 - Ver status do herói");
        System.out.println("2 - Explorar / Lutar");
        System.out.println("3 - Abrir inventário");
        System.out.println("4 - Visitar loja");
        System.out.println("5 - Sair do jogo");
        System.out.println();
        System.out.print("Escolha uma opção: ");
    }

    /** Exercícios 36 e 42 — delega para Entrada, que trata entradas inválidas com try-catch. */
    public int lerOpcao(Scanner scanner) {
        return entrada.lerInteiro(scanner);
    }

    /** Exercício 36 — switch direcionando cada opção. */
    public void executarOpcao(int opcao, Scanner scanner) {
        switch (opcao) {
            case 1:
                impressora.imprimirHeroi(heroi);
                break;
            case 2:
                explorar(scanner);
                break;
            case 3:
                abrirInventario();
                break;
            case 4:
                visitarLoja(scanner);
                break;
            case 5:
                System.out.println("Saindo do jogo...");
                emExecucao = false;
                break;
            case Entrada.ENTRADA_ENCERRADA:
                System.out.println("\nEntrada encerrada. Saindo do jogo...");
                emExecucao = false;
                break;
            default:
                System.out.println("Opção inexistente! Escolha um número de 1 a 5.");
        }
    }

    /** Exercício 37 — laço principal. */
    public void iniciar(Scanner scanner) {
        exibirBoasVindas();
        while (emExecucao) {
            exibirMenu();
            int opcao = lerOpcao(scanner);
            executarOpcao(opcao, scanner);

            // Condições de parada: herói morreu ou o chefe final caiu
            if (!heroi.estaVivo() || chefeDerrotado) {
                emExecucao = false;
            }
        }
        exibirMensagemFinal();
    }

    public void exibirMensagemFinal() {
        if (chefeDerrotado) {
            System.out.println();
            System.out.println("=====================================");
            System.out.println("           PARABÉNS, HERÓI!");
            System.out.println("=====================================");
            System.out.println();
            System.out.println("Você derrotou o Guardião Sombrio!");
            System.out.println();
            System.out.println("O Reino de Eldoria foi salvo!");
            System.out.println();
            System.out.println("Obrigado por jogar.");
            System.out.println("=====================================");
        } else if (!heroi.estaVivo()) {
            System.out.println();
            System.out.println("=====================================");
            System.out.println("             GAME OVER");
            System.out.println("=====================================");
            System.out.println();
            System.out.println("Seu herói foi derrotado.");
            System.out.println();
            System.out.println("Sua jornada terminou...");
            System.out.println("=====================================");
        } else {
            System.out.println("Até a próxima aventura!");
        }
    }

    /** Fase em andamento, ou null se não houver mais fases. */
    public Fase faseAtual() {
        if (fases == null || indiceFaseAtual < 0 || indiceFaseAtual >= fases.length) {
            return null;
        }
        return fases[indiceFaseAtual];
    }

    /** Opção 2 do menu: entra na fase atual e luta. */
    public void explorar(Scanner scanner) {
        Fase fase = faseAtual();
        if (fase == null) {
            System.out.println("Não há mais fases para explorar.");
            return;
        }
        System.out.println();
        System.out.println("Você entra em: " + fase.nome);
        System.out.println("Um inimigo aparece! " + fase.inimigo.gerarResumo());

        boolean venceu = batalha.iniciarBatalha(heroi, fase.inimigo, pocaoPadrao, scanner);

        if (venceu) {
            avancarFase();
        } else if (!heroi.estaVivo()) {
            emExecucao = false; // morreu: fim de jogo
        } else {
            fase.inimigo.restaurarVida(); // fugiu: o monstro se recupera
            System.out.println("O inimigo se recuperou enquanto você fugia.");
        }
    }

    /**
     * Exercício 40 — recompensa (uma vez), nível, fase concluída, próxima fase.
     * Só avança se o inimigo da fase atual estiver realmente derrotado.
     */
    public void avancarFase() {
        Fase fase = faseAtual();
        if (fase == null) {
            return;
        }
        if (fase.inimigo.estaVivo()) {
            System.out.println("Você ainda precisa derrotar " + fase.inimigo.nome + "!");
            return;
        }
        if (fase.concluida) {
            System.out.println("Esta fase já foi concluída. Nenhuma recompensa repetida.");
            return;
        }

        int nivelAntes = heroi.nivel;
        batalha.concederRecompensa(heroi, fase.inimigo); // idempotente: no máximo uma vez
        heroi.verificarSubidaDeNivel();
        if (heroi.nivel > nivelAntes) {
            System.out.println("*** " + heroi.nome + " subiu para o nível " + heroi.nivel
                    + "! Vida restaurada, ataque e vida máxima aumentados. ***");
        }

        fase.concluida = true;
        indiceFaseAtual++;

        if (indiceFaseAtual >= fases.length) {
            chefeDerrotado = true; // venceu a última fase = chefe final derrotado
        } else {
            System.out.println("Fase concluída! Próximo destino: " + fases[indiceFaseAtual].nome);
        }
    }

    /** Exercício 39 — opção 3 do menu. */
    public void abrirInventario() {
        impressora.imprimirInventario(heroi);
    }

    /** Exercício 39 — opção 4 do menu. */
    public void visitarLoja(Scanner scanner) {
        boolean naLoja = true;
        while (naLoja) {
            System.out.println();
            System.out.println("========== LOJA ==========");
            System.out.println("Seu ouro: " + heroi.ouro);
            System.out.println("1 - Comprar " + pocaoPadrao.nome + " (+" + pocaoPadrao.pontosCura
                    + " de vida) - " + pocaoPadrao.preco + " de ouro");
            System.out.println("2 - Comprar arma");
            System.out.println("3 - Voltar ao menu principal");
            System.out.print("Escolha: ");

            int opcao = entrada.lerInteiro(scanner);
            switch (opcao) {
                case 1:
                    if (loja.comprarPocao(heroi, pocaoPadrao)) {
                        System.out.println("Você comprou uma " + pocaoPadrao.nome + "!");
                    } else {
                        System.out.println("Ouro insuficiente!");
                    }
                    break;
                case 2:
                    menuArmas(scanner);
                    break;
                case 3:
                    naLoja = false;
                    break;
                case Entrada.ENTRADA_ENCERRADA:
                    naLoja = false;
                    break;
                default:
                    System.out.println("Opção inexistente!");
            }
        }
    }

    private void menuArmas(Scanner scanner) {
        System.out.println("---- Armas ----");
        for (int i = 0; i < armasDaLoja.length; i++) {
            System.out.println((i + 1) + " - " + armasDaLoja[i].nome + " (+" + armasDaLoja[i].bonusAtaque
                    + " de ataque) - " + armasDaLoja[i].preco + " de ouro");
        }
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int escolha = entrada.lerInteiro(scanner);

        if (escolha == 0 || escolha == Entrada.ENTRADA_ENCERRADA) {
            return;
        }
        if (escolha < 1 || escolha > armasDaLoja.length) {
            System.out.println("Arma inexistente!");
            return;
        }
        Arma arma = armasDaLoja[escolha - 1];

        // Não deixa o jogador gastar ouro com uma arma pior ou igual à que já tem
        Arma atual = (heroi.inventario == null) ? null : heroi.inventario.armaEquipada;
        if (atual != null && arma.bonusAtaque <= atual.bonusAtaque) {
            System.out.println("Você já tem uma arma igual ou melhor (" + atual.nome + ").");
            return;
        }
        if (loja.comprarArma(heroi, arma)) {
            System.out.println("Você comprou e equipou: " + arma.nome + "! Ataque total: "
                    + heroi.calcularAtaqueTotal());
        } else {
            System.out.println("Ouro insuficiente!");
        }
    }
}
