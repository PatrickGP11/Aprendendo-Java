package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

/** Exercícios 24, 25 e 26 — ataque, contra-ataque e turno completo. */
public class CombateTest01 {
    static Heroi novoHeroi() {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        return h;
    }

    static Monstro novoGoblin() {
        Monstro m = new Monstro();
        new CadastroMonstro().cadastrar(m, "Goblin", 30, 6, 1, 20, 40);
        return m;
    }

    public static void main(String[] args) {
        Batalha batalha = new Batalha();

        System.out.println("=== Exercício 24: ataque do herói ===");
        Heroi heroi = novoHeroi();
        Monstro goblin = novoGoblin();
        batalha.atacarComHeroi(heroi, goblin);
        Verificador.checar("Goblin: 30 - (10-1) = 21", 21, goblin.vida);

        System.out.println("\n=== Exercício 25: contra-ataque ===");
        batalha.atacarComMonstro(goblin, heroi);
        Verificador.checar("Herói: 100 - (6-3) = 97", 97, heroi.vida);

        System.out.println("\n=== Ninguém morto ataca ===");
        Monstro morto = novoGoblin();
        morto.vida = 0;
        batalha.atacarComHeroi(heroi, morto);
        Verificador.checar("Monstro morto continua com 0", 0, morto.vida);
        Heroi heroiMorto = novoHeroi();
        heroiMorto.vida = 0;
        batalha.atacarComMonstro(goblin, heroiMorto);
        Verificador.checar("Herói morto continua com 0", 0, heroiMorto.vida);

        System.out.println("\n=== Exercício 26: turnos até alguém ser derrotado ===");
        Heroi h2 = novoHeroi();
        Monstro g2 = novoGoblin();
        int turnos = 0;
        while (h2.estaVivo() && g2.estaVivo()) {
            turnos++;
            System.out.println("--- Turno " + turnos + " ---");
            batalha.executarTurno(h2, g2);
        }
        Verificador.checar("Goblin derrotado", false, g2.estaVivo());
        Verificador.checar("Herói sobreviveu", true, h2.estaVivo());
        Verificador.checar("Goblin (30 de vida, dano 9) cai em 4 turnos", 4, turnos);
        // No 4º turno o goblin morre antes de contra-atacar: 3 contra-ataques de 3 de dano
        Verificador.checar("Herói levou 3 contra-ataques: 100 - 9", 91, h2.vida);

        Verificador.resumo();
    }
}
