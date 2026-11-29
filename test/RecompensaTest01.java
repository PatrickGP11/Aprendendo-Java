package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

/** Exercício 30 — recompensa só após vitória e só uma vez. */
public class RecompensaTest01 {
    public static void main(String[] args) {
        Batalha batalha = new Batalha();
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 10, 3);
        Monstro goblin = new Monstro();
        new CadastroMonstro().cadastrar(goblin, "Goblin", 30, 6, 1, 20, 40);

        System.out.println("=== Recompensa com o monstro VIVO ===");
        heroi.receberRecompensa(goblin);
        Verificador.checar("Ouro não muda (30)", 30, heroi.ouro);
        Verificador.checar("XP não muda (0)", 0, heroi.experiencia);
        Verificador.checar("concederRecompensa retorna false", false, batalha.concederRecompensa(heroi, goblin));

        System.out.println("\n=== Luta e vitória ===");
        batalha.lutarAteOFim(heroi, goblin);
        Verificador.checar("Ouro: 30 + 20", 50, heroi.ouro);
        Verificador.checar("XP: 0 + 40", 40, heroi.experiencia);

        System.out.println("\n=== Tentar receber DE NOVO a mesma vitória ===");
        heroi.receberRecompensa(goblin);
        batalha.concederRecompensa(heroi, goblin);
        Verificador.checar("Ouro continua 50", 50, heroi.ouro);
        Verificador.checar("XP continua 40", 40, heroi.experiencia);

        System.out.println("\n=== Herói derrotado não recebe nada ===");
        Heroi fraco = new Heroi();
        new CadastroHeroi().cadastrar(fraco, "Fraco", 5, 1, 0);
        Monstro esqueleto = new Monstro();
        new CadastroMonstro().cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 70);
        boolean venceu = batalha.lutarAteOFim(fraco, esqueleto);
        Verificador.checar("Herói fraco perde", false, venceu);
        Verificador.checar("Ouro continua 30", 30, fraco.ouro);

        Verificador.resumo();
    }
}
