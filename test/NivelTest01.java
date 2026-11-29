package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;

/** Exercícios 31 e 48 — sistema de experiência e níveis. */
public class NivelTest01 {
    static Heroi novo(int xp) {
        Heroi h = new Heroi();
        new CadastroHeroi().cadastrar(h, "Arthur", 100, 10, 3); // nível 1, ataque 10, vida máx 100
        h.experiencia = xp;
        return h;
    }

    public static void main(String[] args) {
        System.out.println("=== Experiência abaixo do necessário (99 de 100) ===");
        Heroi a = novo(99);
        a.verificarSubidaDeNivel();
        Verificador.checar("Nível continua 1", 1, a.nivel);
        Verificador.checar("XP continua 99", 99, a.experiencia);
        Verificador.checar("Ataque continua 10", 10, a.ataque);
        Verificador.checar("Vida máxima continua 100", 100, a.vidaMaxima);

        System.out.println("\n=== Experiência exatamente igual (100) ===");
        Heroi b = novo(100);
        b.vida = 20; // ferido: deve ser curado ao subir
        b.verificarSubidaDeNivel();
        Verificador.checar("Nível 2", 2, b.nivel);
        Verificador.checar("XP restante 0", 0, b.experiencia);
        Verificador.checar("Ataque 10 + 3", 13, b.ataque);
        Verificador.checar("Vida máxima 100 + 10", 110, b.vidaMaxima);
        Verificador.checar("Vida restaurada ao máximo", 110, b.vida);

        System.out.println("\n=== Experiência para subir DOIS níveis (350) ===");
        // nível 1 -> 2 custa 100; nível 2 -> 3 custa 200; sobram 50
        Heroi c = novo(350);
        c.verificarSubidaDeNivel();
        Verificador.checar("Nível 3", 3, c.nivel);
        Verificador.checar("XP restante: 350 - 100 - 200", 50, c.experiencia);
        Verificador.checar("Ataque 10 + 3 + 3", 16, c.ataque);
        Verificador.checar("Vida máxima 100 + 10 + 10", 120, c.vidaMaxima);
        Verificador.checar("Vida cheia", 120, c.vida);

        System.out.println("\n=== Experiência zero ===");
        Heroi d = novo(0);
        d.verificarSubidaDeNivel();
        Verificador.checar("Nível continua 1", 1, d.nivel);
        Verificador.checar("XP continua 0", 0, d.experiencia);

        System.out.println("\n=== Proteção: nível inválido (0) não trava o programa ===");
        Heroi e = novo(10);
        e.nivel = 0;
        e.verificarSubidaDeNivel();
        Verificador.checar("Nível corrigido para 1", 1, e.nivel);

        Verificador.resumo();
    }
}
