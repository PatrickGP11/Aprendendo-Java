package rpg.dominio;

/**
 * Exercícios 22 e 43 — Preenche um Heroi RECEBIDO POR REFERÊNCIA.
 * Retorna boolean (evolução do exercício 22 para o 43): true = cadastrou, false = dados inválidos.
 * Dados inválidos não alteram o herói.
 */
public class CadastroHeroi {

    public boolean cadastrar(Heroi heroi, String nome, int vidaMaxima, int ataque, int defesa) {
        if (heroi == null) {
            System.out.println("Erro: herói inexistente.");
            return false;
        }
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome não pode ser vazio.");
            return false;
        }
        if (vidaMaxima <= 0) {
            System.out.println("Erro: a vida máxima deve ser maior que zero.");
            return false;
        }
        if (ataque < 0) {
            System.out.println("Erro: o ataque não pode ser negativo.");
            return false;
        }
        if (defesa < 0) {
            System.out.println("Erro: a defesa não pode ser negativa.");
            return false;
        }

        heroi.nome = nome.trim();
        heroi.vidaMaxima = vidaMaxima;
        heroi.vida = vidaMaxima;        // começa com vida cheia
        heroi.ataque = ataque;
        heroi.defesa = defesa;
        heroi.nivel = 1;
        heroi.experiencia = 0;
        heroi.ouro = 30;
        heroi.inventario = new Inventario();
        heroi.inventario.quantidadePocoes = 2;
        heroi.inventario.armaEquipada = null;
        return true;
    }
}
