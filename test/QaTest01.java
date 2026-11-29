package rpg.test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import rpg.dominio.Arma;
import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;
import rpg.dominio.Loja;
import rpg.dominio.Monstro;
import rpg.dominio.Pocao;

/**
 * Exercício 49 — Relatório de QA automatizado.
 * Cada caso de teste roda o jogo de verdade (com um Scanner que simula o jogador),
 * compara o resultado obtido com o esperado e imprime o relatório em formato Markdown.
 */
public class QaTest01 {
    static PrintStream original = System.out;
    static ByteArrayOutputStream buffer;
    static List<String[]> casos = new ArrayList<String[]>();
    static int aprovados = 0;

    // ---- captura de tudo que o jogo imprime, para o teste poder inspecionar ----
    static void iniciarCaptura() {
        buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    static String pararCaptura() {
        System.out.flush();
        System.setOut(original);
        try {
            return buffer.toString("UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    static void registrar(String funcionalidade, String entrada, String esperado, String obtido,
                          boolean ok, String observacoes) {
        String id = String.format("QA-%03d", casos.size() + 1);
        if (ok) {
            aprovados++;
        }
        casos.add(new String[]{id, funcionalidade, entrada, esperado, obtido, ok ? "Aprovado" : "Reprovado", observacoes});
    }

    // ---- fábricas ----
    static Heroi heroi() {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        return h;
    }

    static Jogo jogo(Heroi h) {
        Jogo j = new Jogo();
        j.titulo = "RPG: A Jornada de Eldoria";
        j.configurar(h, j.criarFases());
        return j;
    }

    static Pocao pocao() {
        Pocao p = new Pocao();
        p.nome = "Poção de Cura";
        p.pontosCura = 30;
        p.preco = 15;
        return p;
    }

    public static void main(String[] args) {
        Loja loja = new Loja();
        Batalha batalha = new Batalha();

        // QA-001 Cadastro do herói
        Heroi h1 = heroi();
        boolean ok1 = h1.nome.equals("Arthur") && h1.vida == 100 && h1.nivel == 1 && h1.experiencia == 0
                && h1.ouro == 30 && h1.inventario.quantidadePocoes == 2;
        registrar("Cadastro do herói", "Arthur, 100 de vida, ataque 10, defesa 3",
                "Nível 1, XP 0, ouro 30, 2 poções, vida cheia",
                "Nível " + h1.nivel + ", XP " + h1.experiencia + ", ouro " + h1.ouro + ", "
                        + h1.inventario.quantidadePocoes + " poções, vida " + h1.vida,
                ok1, "-");

        // QA-002 Cadastro inválido
        Heroi h2 = new Heroi();
        iniciarCaptura();
        boolean r2 = new CadastroHeroi().cadastrar(h2, "", 100, 10, 3);
        String msg2 = pararCaptura().trim();
        registrar("Cadastro do herói (inválido)", "Nome vazio", "Cadastro recusado e herói sem dados",
                "Retorno " + r2 + "; nome = " + h2.nome + "; mensagem: " + msg2, !r2 && h2.nome == null, "-");

        // QA-003 Compra de poção
        Heroi h3 = heroi();
        boolean r3 = loja.comprarPocao(h3, pocao());
        registrar("Compra de poção", "Herói com 30 de ouro compra poção de 15",
                "Ouro 15 e 3 poções", "Retorno " + r3 + "; ouro " + h3.ouro + "; poções " + h3.inventario.quantidadePocoes,
                r3 && h3.ouro == 15 && h3.inventario.quantidadePocoes == 3, "-");

        // QA-004 Compra sem ouro
        Heroi h4 = heroi();
        Arma aco = new Arma();
        aco.nome = "Espada de Aço";
        aco.bonusAtaque = 14;
        aco.preco = 120;
        boolean r4 = loja.comprarArma(h4, aco);
        registrar("Compra de arma (sem ouro)", "Herói com 30 de ouro tenta comprar arma de 120",
                "Compra recusada; ouro 30; sem arma",
                "Retorno " + r4 + "; ouro " + h4.ouro + "; arma " + (h4.inventario.armaEquipada == null ? "nenhuma" : "equipada"),
                !r4 && h4.ouro == 30 && h4.inventario.armaEquipada == null, "-");

        // QA-005 Compra de arma
        Heroi h5 = heroi();
        h5.ouro = 100;
        Arma ferro = new Arma();
        ferro.nome = "Espada de Ferro";
        ferro.bonusAtaque = 8;
        ferro.preco = 60;
        boolean r5 = loja.comprarArma(h5, ferro);
        registrar("Compra de arma", "Herói com 100 de ouro compra Espada de Ferro (60)",
                "Ouro 40, ataque total 18", "Retorno " + r5 + "; ouro " + h5.ouro + "; ataque total " + h5.calcularAtaqueTotal(),
                r5 && h5.ouro == 40 && h5.calcularAtaqueTotal() == 18, "-");

        // QA-006 Uso de poção
        Heroi h6 = heroi();
        h6.vida = 40;
        boolean r6 = h6.usarPocao(pocao());
        registrar("Uso de poção", "Herói com 40/100 de vida usa poção de 30",
                "Vida 70 e 1 poção restante", "Retorno " + r6 + "; vida " + h6.vida + "; poções " + h6.inventario.quantidadePocoes,
                r6 && h6.vida == 70 && h6.inventario.quantidadePocoes == 1, "-");

        // QA-007 Vitória em batalha
        Jogo j7 = jogo(heroi());
        Monstro goblin = j7.fases[0].inimigo;
        iniciarCaptura();
        boolean r7 = j7.batalha.iniciarBatalha(j7.heroi, goblin, j7.pocaoPadrao, new Scanner("1\n1\n1\n1\n1\n"));
        pararCaptura();
        registrar("Vitória em batalha", "Herói com 100 de vida contra Goblin; jogador ataca",
                "Retorna true; Goblin com 0 de vida",
                "Retorno " + r7 + "; vida do Goblin " + goblin.vida + "; vida do herói " + j7.heroi.vida,
                r7 && goblin.vida == 0, "Recompensa só é entregue em avancarFase");

        // QA-008 Derrota em batalha (jogo completo -> GAME OVER)
        Heroi fraco = heroi();
        fraco.vida = 3;
        Jogo j8 = jogo(fraco);
        iniciarCaptura();
        j8.iniciar(new Scanner("2\n1\n"));
        String saida8 = pararCaptura();
        registrar("Derrota em batalha", "Herói com 3 de vida entra na Floresta e ataca",
                "Mensagem GAME OVER e jogo encerrado",
                "Herói vivo? " + fraco.estaVivo() + "; GAME OVER exibido? " + saida8.contains("GAME OVER")
                        + "; emExecucao " + j8.emExecucao,
                !fraco.estaVivo() && saida8.contains("GAME OVER") && !j8.emExecucao, "-");

        // QA-009 Fuga do combate
        Jogo j9 = jogo(heroi());
        iniciarCaptura();
        j9.executarOpcao(2, new Scanner("1\n3\n")); // ataca uma vez, depois foge
        pararCaptura();
        Monstro g9 = j9.fases[0].inimigo;
        registrar("Fuga do combate", "Ataca uma vez e depois escolhe 3 - Fugir",
                "Sem recompensa (ouro 30), mesma fase, Goblin recuperado (30 de vida)",
                "Ouro " + j9.heroi.ouro + "; fase " + j9.indiceFaseAtual + "; vida do Goblin " + g9.vida,
                j9.heroi.ouro == 30 && j9.indiceFaseAtual == 0 && g9.vida == 30,
                "Bug evitado: sem restaurar a vida, dava para 'bater e fugir' sem risco");

        // QA-010 Subida de nível
        Heroi h10 = heroi();
        h10.experiencia = 100;
        h10.vida = 10;
        h10.verificarSubidaDeNivel();
        registrar("Subida de nível", "Herói com 100 de XP",
                "Nível 2, ataque 13, vida máxima 110, vida cheia, XP 0",
                "Nível " + h10.nivel + ", ataque " + h10.ataque + ", vida máx " + h10.vidaMaxima + ", vida " + h10.vida + ", XP " + h10.experiencia,
                h10.nivel == 2 && h10.ataque == 13 && h10.vidaMaxima == 110 && h10.vida == 110 && h10.experiencia == 0, "-");

        // QA-011 Entrada inválida no menu
        Jogo j11 = jogo(heroi());
        iniciarCaptura();
        j11.iniciar(new Scanner("abc\n@\n\n100\n5\n"));
        String saida11 = pararCaptura();
        registrar("Entrada inválida no menu", "abc, @, linha vazia, 100 e depois 5",
                "Programa não quebra; avisa 'Entrada inválida' e 'Opção inexistente'; sai no 5",
                "Avisou entrada inválida? " + saida11.contains("Entrada inválida")
                        + "; avisou opção inexistente? " + saida11.contains("Opção inexistente")
                        + "; encerrou? " + !j11.emExecucao,
                saida11.contains("Entrada inválida") && saida11.contains("Opção inexistente") && !j11.emExecucao, "-");

        // QA-012 Partida completa: vitória contra o chefe final
        Jogo j12 = jogo(heroi());
        String partida = "2\n1\n1\n1\n1\n"            // Floresta: Goblin (4 ataques)
                + "2\n1\n1\n1\n1\n1\n1\n"             // Caverna: Esqueleto (6 ataques) -> nível 2
                + "4\n2\n2\n3\n"                      // Loja -> armas -> Espada de Ferro -> voltar
                + "2\n1\n1\n1\n1\n1\n";               // Castelo: Guardião
        iniciarCaptura();
        j12.iniciar(new Scanner(partida));
        String saida12 = pararCaptura();
        registrar("Vitória contra o chefe final", "Partida completa: 3 fases, compra da Espada de Ferro",
                "Mensagem PARABÉNS, HERÓI! e jogo encerrado",
                "Chefe derrotado? " + j12.chefeDerrotado + "; mensagem de vitória? " + saida12.contains("PARABÉNS, HERÓI!")
                        + "; nível final " + j12.heroi.nivel + "; ouro final " + j12.heroi.ouro,
                j12.chefeDerrotado && saida12.contains("PARABÉNS, HERÓI!") && !j12.emExecucao, "-");

        // QA-013 Recompensa uma única vez
        Jogo j13 = jogo(heroi());
        j13.fases[0].inimigo.vida = 0;
        iniciarCaptura();
        j13.avancarFase();
        j13.indiceFaseAtual = 0;
        j13.avancarFase(); // tentativa de repetir a recompensa
        pararCaptura();
        registrar("Recompensa única", "avancarFase chamado duas vezes para a mesma vitória",
                "Ouro 50 (30 + 20) e XP 40, sem duplicar",
                "Ouro " + j13.heroi.ouro + "; XP " + j13.heroi.experiencia,
                j13.heroi.ouro == 50 && j13.heroi.experiencia == 40, "-");

        // QA-014 Inventário sem arma
        Heroi h14 = heroi();
        iniciarCaptura();
        boolean semErro = true;
        try {
            new rpg.dominio.ImpressoraRPG().imprimirInventario(h14);
        } catch (NullPointerException e) {
            semErro = false;
        }
        String saida14 = pararCaptura();
        registrar("Inventário sem arma", "Abrir inventário com herói sem arma",
                "Mostra 'Nenhuma arma equipada' sem NullPointerException",
                "Sem erro? " + semErro + "; mostrou a mensagem? " + saida14.contains("Nenhuma arma equipada"),
                semErro && saida14.contains("Nenhuma arma equipada"), "-");

        // QA-015 Sair do jogo
        Jogo j15 = jogo(heroi());
        iniciarCaptura();
        j15.iniciar(new Scanner("5\n"));
        pararCaptura();
        registrar("Sair do jogo", "Escolher a opção 5 no menu", "emExecucao = false",
                "emExecucao = " + j15.emExecucao, !j15.emExecucao, "-");

        imprimirRelatorio();
    }

    static void imprimirRelatorio() {
        System.out.println("# Relatório de QA — RPG: A Jornada de Eldoria");
        System.out.println();
        System.out.println("Resumo: " + aprovados + " de " + casos.size() + " casos aprovados ("
                + (casos.size() - aprovados) + " reprovados).");
        System.out.println();
        for (String[] c : casos) {
            System.out.println("## " + c[0] + " — " + c[1]);
            System.out.println("- **Entrada:** " + c[2]);
            System.out.println("- **Resultado esperado:** " + c[3]);
            System.out.println("- **Resultado obtido:** " + c[4]);
            System.out.println("- **Status:** " + c[5]);
            System.out.println("- **Observações:** " + c[6]);
            System.out.println();
        }
    }
}
