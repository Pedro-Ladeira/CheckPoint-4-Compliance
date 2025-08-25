// Pedro Augusto costa Ladeira | RM 558514
package br.com.fiap.pedro.apdex;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static br.com.fiap.pedro.apdex.ApdexPedroAugustoCostaLadeira558514.*;

@DisplayName("Testes de APDEX - Pedro Augusto costa Ladeira (RM 558514)")
public class ApdexTestPedroAugustoCostaLadeira558514 {

    static long N;
    static long[][] casos; // {S, T, F, classificaçãoEsperadaComoIndice}

    @BeforeAll
    static void prepararAmostras() {
        N = TOTAL_AMOSTRAS;

        // Valores para gerar APDEX em cada faixa
        casos = new long[][]{
                {541_756, 5, 16_753, 0}, // EXCELENTE
                {502_660, 5, 55_849, 1}, // BOM
                {418_883, 5, 139_626, 2}, // RAZOAVEL
                {335_106, 5, 223_403, 3}, // RUIM
                {223_403, 5, 335_106, 4}  // INACEITAVEL
        };
        for (long[] c : casos) {
            long soma = c[0] + c[1] + c[2];
            assertEquals(N, soma, "Soma S+T+F deve ser N em todos os casos de teste.");
        }
    }

    @Test
    @DisplayName("Calcula e classifica EXCELENTE (>= 0.94)")
    void testExcelente() {
        double apdex = calcularApdex(casos[0][0], casos[0][1], casos[0][2]);
        assertEquals(Classificacao.EXCELENTE, classificar(apdex));
        assertTrue(apdex >= 0.94 && apdex <= 1.0);
    }

    @Test
    @DisplayName("Calcula e classifica BOM (>= 0.85 e < 0.94)")
    void testBom() {
        double apdex = calcularApdex(casos[1][0], casos[1][1], casos[1][2]);
        assertEquals(Classificacao.BOM, classificar(apdex));
        assertTrue(apdex >= 0.85 && apdex < 0.94);
    }

    @Test
    @DisplayName("Calcula e classifica RAZOAVEL (>= 0.70 e < 0.85)")
    void testRazoavel() {
        double apdex = calcularApdex(casos[2][0], casos[2][1], casos[2][2]);
        assertEquals(Classificacao.RAZOAVEL, classificar(apdex));
        assertTrue(apdex >= 0.70 && apdex < 0.85);
    }

    @Test
    @DisplayName("Calcula e classifica RUIM (>= 0.50 e < 0.70)")
    void testRuim() {
        double apdex = calcularApdex(casos[3][0], casos[3][1], casos[3][2]);
        assertEquals(Classificacao.RUIM, classificar(apdex));
        assertTrue(apdex >= 0.50 && apdex < 0.70);
    }

    @Test
    @DisplayName("Calcula e classifica INACEITAVEL (< 0.50)")
    void testInaceitavel() {
        double apdex = calcularApdex(casos[4][0], casos[4][1], casos[4][2]);
        assertEquals(Classificacao.INACEITAVEL, classificar(apdex));
        assertTrue(apdex < 0.50);
    }

    @Test
    @DisplayName("Validações: negativos não são permitidos")
    void testNegativos() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calcularApdex(-1, 0, N + 1));
        assertTrue(ex.getMessage().contains("negativos"));
    }

    @Test
    @DisplayName("Validações: N deve ser exatamente o RM")
    void testTotalAmostrasDiferente() {
        assertThrows(IllegalArgumentException.class,
                () -> calcularApdex(N - 1, 0, 0));
    }

    @Test
    @DisplayName("Validações: N não pode ser zero")
    void testNZero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calcularApdex(0, 0, 0));
        assertTrue(ex.getMessage().toLowerCase().contains("maior que zero"));
    }

    @Test
    @DisplayName("Validações: classificar exige valor dentro de [0,1]")
    void testClassificarForaDoIntervalo() {
        assertThrows(IllegalArgumentException.class, () -> classificar(-0.01));
        assertThrows(IllegalArgumentException.class, () -> classificar(1.01));
        assertThrows(IllegalArgumentException.class, () -> classificar(Double.NaN));
    }
}
