package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

/** Exercício 47 — limites do combate (tabela do enunciado). */
public class BatalhaTest01 {
    static Heroi heroi(int vida) {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3);
        h.vida = vida;
        return h;
    }

    static Monstro monstro(int vida) {
        Monstro m = new Monstro();
        new CadastroMonstro().cadastrar(m, "Goblin", 30, 6, 1, 20, 40);
        m.vida = vida;
        return m;
    }

    public static void main(String[] args) {
        Batalha batalha = new Batalha();

        System.out.println("=== 100 x 30: batalha normal ===");
        Heroi h1 = heroi(100);
        Monstro m1 = monstro(30);
        Verificador.checar("Herói vence", true, batalha.lutarAteOFim(h1, m1));

        System.out.println("\n=== 1 x 30: herói pode ser derrotado ===");
        Heroi h2 = heroi(1);
        Monstro m2 = monstro(30);
        Verificador.checar("Herói perde", false, batalha.lutarAteOFim(h2, m2));
        Verificador.checar("Vida do herói é 0 (nunca negativa)", 0, h2.vida);
        Verificador.checar("Monstro ainda vivo", true, m2.estaVivo());

        System.out.println("\n=== 100 x 1: monstro pode ser derrotado ===");
        Heroi h3 = heroi(100);
        Monstro m3 = monstro(1);
        batalha.executarTurno(h3, m3);
        Verificador.checar("Monstro morre", false, m3.estaVivo());
        Verificador.checar("Vida do monstro é 0 (nunca negativa)", 0, m3.vida);
        Verificador.checar("Monstro morto não contra-ataca (herói intacto)", 100, h3.vida);

        System.out.println("\n=== 0 x 30: herói morto não pode atacar ===");
        Heroi h4 = heroi(0);
        Monstro m4 = monstro(30);
        batalha.atacarComHeroi(h4, m4);
        Verificador.checar("Monstro intacto", 30, m4.vida);

        System.out.println("\n=== 100 x 0: monstro morto não pode atacar ===");
        Heroi h5 = heroi(100);
        Monstro m5 = monstro(0);
        batalha.atacarComMonstro(m5, h5);
        Verificador.checar("Herói intacto", 100, h5.vida);

        System.out.println("\n=== Dano nunca é negativo ===");
        Monstro tanque = monstro(30);
        tanque.defesa = 500;
        Verificador.checar("Herói causa no mínimo 1", 1, heroi(100).calcularDano(tanque.defesa));
        Heroi blindado = heroi(100);
        blindado.defesa = 500;
        Verificador.checar("Monstro causa no mínimo 1", 1, tanque.calcularDano(blindado.defesa));

        Verificador.resumo();
    }
}
