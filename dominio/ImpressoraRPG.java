package rpg.dominio;

/** Exercícios 21 e 41 — Centraliza as impressões para não repetir println nos testes. */
public class ImpressoraRPG {

    public void imprimirHeroi(Heroi heroi) {
        if (heroi == null) {
            System.out.println("Herói inexistente.");
            return;
        }
        System.out.println("---------- HERÓI ----------");
        System.out.println(heroi.gerarResumo());
        System.out.println("Experiência: " + heroi.experiencia + "/" + (heroi.nivel * 100));
        System.out.println("Ouro: " + heroi.ouro);
        System.out.println("---------------------------");
    }

    public void imprimirMonstro(Monstro monstro) {
        if (monstro == null) {
            System.out.println("Monstro inexistente.");
            return;
        }
        System.out.println("--------- MONSTRO ---------");
        System.out.println(monstro.gerarResumo());
        System.out.println("---------------------------");
    }

    /** Exercício 41 — nunca lança NullPointerException, mesmo sem arma ou sem inventário. */
    public void imprimirInventario(Heroi heroi) {
        if (heroi == null) {
            System.out.println("Herói inexistente.");
            return;
        }
        System.out.println("-------- INVENTÁRIO --------");
        System.out.println("Herói: " + heroi.nome);
        if (heroi.inventario == null || heroi.inventario.armaEquipada == null) {
            System.out.println("Arma: Nenhuma arma equipada");
        } else {
            Arma arma = heroi.inventario.armaEquipada;
            System.out.println("Arma: " + arma.nome + " (+" + arma.bonusAtaque + " de ataque)");
        }
        int pocoes = (heroi.inventario == null) ? 0 : heroi.inventario.quantidadePocoes;
        System.out.println("Poções: " + pocoes);
        System.out.println("Ouro: " + heroi.ouro);
        System.out.println("----------------------------");
    }
}
