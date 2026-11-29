package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

/** Exercícios 22, 23 e 43 — cadastros e validações. */
public class CadastroTest01 {
    public static void main(String[] args) {
        CadastroHeroi cadastro = new CadastroHeroi();

        System.out.println("=== Exercício 22: cadastro de dois heróis com o mesmo método ===");
        Heroi arthur = new Heroi();
        Heroi luna = new Heroi();
        cadastro.cadastrar(arthur, "Arthur", 100, 15, 5);
        cadastro.cadastrar(luna, "Luna", 80, 20, 3);
        Verificador.checar("Arthur: vida = vida máxima", 100, arthur.vida);
        Verificador.checar("Luna: vida = vida máxima", 80, luna.vida);
        Verificador.checar("Nível inicial", 1, arthur.nivel);
        Verificador.checar("Experiência inicial", 0, arthur.experiencia);
        Verificador.checar("Ouro inicial", 30, arthur.ouro);
        Verificador.checar("Duas poções iniciais", 2, arthur.inventario.quantidadePocoes);
        arthur.inventario.quantidadePocoes = 0;
        Verificador.checar("Inventários são independentes (Luna ainda tem 2)", 2, luna.inventario.quantidadePocoes);

        System.out.println("\n=== Exercício 23: cadastro de monstros ===");
        CadastroMonstro cm = new CadastroMonstro();
        Monstro goblin = new Monstro();
        Monstro esqueleto = new Monstro();
        Monstro guardiao = new Monstro();
        cm.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);
        cm.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 70);
        cm.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 150);
        System.out.println(goblin.gerarResumo());
        System.out.println(esqueleto.gerarResumo());
        System.out.println(guardiao.gerarResumo());

        System.out.println("\n=== Exercício 43: entradas inválidas ===");
        Heroi h = new Heroi();
        Verificador.checar("Nome vazio", false, cadastro.cadastrar(h, "", 100, 10, 3));
        Verificador.checar("Nome só com espaços", false, cadastro.cadastrar(h, "   ", 100, 10, 3));
        Verificador.checar("Nome null", false, cadastro.cadastrar(h, null, 100, 10, 3));
        Verificador.checar("Vida máxima zero", false, cadastro.cadastrar(h, "Teste", 0, 10, 3));
        Verificador.checar("Vida máxima negativa", false, cadastro.cadastrar(h, "Teste", -5, 10, 3));
        Verificador.checar("Ataque negativo", false, cadastro.cadastrar(h, "Teste", 100, -1, 3));
        Verificador.checar("Defesa negativa", false, cadastro.cadastrar(h, "Teste", 100, 10, -1));
        Verificador.checar("Herói null", false, cadastro.cadastrar(null, "Teste", 100, 10, 3));
        Verificador.checar("Nada foi gravado no herói inválido (nome continua null)", true, h.nome == null);
        Verificador.checar("Dados válidos funcionam", true, cadastro.cadastrar(h, "  Teste  ", 100, 0, 0));
        Verificador.checar("O nome é aparado (trim)", "Teste", h.nome);

        Verificador.resumo();
    }
}
