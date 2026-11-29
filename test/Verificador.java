package rpg.test;

/**
 * Ajudante dos testes: compara "esperado" x "obtido" e imprime [OK] ou [FALHOU].
 * (Sem JUnit, pois o projeto não usa frameworks.)
 */
public class Verificador {
    public static int aprovados = 0;
    public static int reprovados = 0;

    public static boolean checar(String descricao, int esperado, int obtido) {
        return registrar(descricao, esperado == obtido, String.valueOf(esperado), String.valueOf(obtido));
    }

    public static boolean checar(String descricao, boolean esperado, boolean obtido) {
        return registrar(descricao, esperado == obtido, String.valueOf(esperado), String.valueOf(obtido));
    }

    public static boolean checar(String descricao, String esperado, String obtido) {
        boolean igual = (esperado == null) ? obtido == null : esperado.equals(obtido);
        return registrar(descricao, igual, esperado, obtido);
    }

    private static boolean registrar(String descricao, boolean ok, String esperado, String obtido) {
        if (ok) {
            aprovados++;
            System.out.println("[OK]     " + descricao + " -> " + obtido);
        } else {
            reprovados++;
            System.out.println("[FALHOU] " + descricao + " -> esperado: " + esperado + " | obtido: " + obtido);
        }
        return ok;
    }

    public static void resumo() {
        System.out.println();
        System.out.println("Resultado: " + aprovados + " aprovado(s), " + reprovados + " reprovado(s).");
    }
}
