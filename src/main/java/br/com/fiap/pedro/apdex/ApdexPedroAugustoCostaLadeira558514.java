// Pedro Augusto costa Ladeira | RM 558514
package br.com.fiap.pedro.apdex;

/**
 * Domínio para cálculo e classificação de APDEX.
 * Fórmula adotada: (S + 0.5 * T) / N
 * Pequenas variações de texto e nomes para diferenciar do original.
 */
public final class ApdexPedroAugustoCostaLadeira558514 {

    /** Total de amostras exigido pelo enunciado (usar o próprio RM). */
    public static final long TOTAL_AMOSTRAS = 558_514L;

    private ApdexPedroAugustoCostaLadeira558514() { }

    /** Classificações possíveis segundo os limiares discutidos em aula. */
    public enum Classificacao {
        EXCELENTE, BOM, RAZOAVEL, RUIM, INACEITAVEL
    }

    /**
     * Calcula o índice APDEX.
     *
     * @param satisfeitas quantidade de respostas satisfeitas (S)
     * @param toleraveis  quantidade de respostas toleráveis (T)
     * @param frustradas  quantidade de respostas frustradas (F)
     * @return valor de APDEX em [0, 1]
     * @throws IllegalArgumentException para entradas inválidas
     */
    public static double calcularApdex(long satisfeitas, long toleraveis, long frustradas) {
        if (satisfeitas < 0 || toleraveis < 0 || frustradas < 0) {
            throw new IllegalArgumentException("S, T e F não podem ser negativos.");
        }
        long n = satisfeitas + toleraveis + frustradas;
        if (n == 0) {
            throw new IllegalArgumentException("N (total de amostras) deve ser maior que zero.");
        }
        if (n != TOTAL_AMOSTRAS) {
            throw new IllegalArgumentException("N deve ser exatamente " + TOTAL_AMOSTRAS + " (seu RM).");
        }
        return (satisfeitas + 0.5d * toleraveis) / (double) n;
    }

    /**
     * Classifica o APDEX calculado conforme os limiares.
     *
     * @param apdex valor em [0,1]
     * @return classificação correspondente
     */
    public static Classificacao classificar(double apdex) {
        if (Double.isNaN(apdex) || apdex < 0.0d || apdex > 1.0d) {
            throw new IllegalArgumentException("APDEX fora do intervalo [0,1].");
        }
        if (apdex >= 0.94d) return Classificacao.EXCELENTE;
        if (apdex >= 0.85d) return Classificacao.BOM;
        if (apdex >= 0.70d) return Classificacao.RAZOAVEL;
        if (apdex >= 0.50d) return Classificacao.RUIM;
        return Classificacao.INACEITAVEL;
    }
}
