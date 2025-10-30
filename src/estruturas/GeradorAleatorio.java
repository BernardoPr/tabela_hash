package estruturas;

/**
 * Implementação de um gerador de números pseudo-aleatórios.
 * Não utiliza a classe Random do Java.
 * Usa o algoritmo Linear Congruential Generator (LCG).
 */
public class GeradorAleatorio {
    private long semente;
    private static final long MULTIPLICADOR = 1103515245L;
    private static final long INCREMENTO = 12345L;
    private static final long MODULO = 2147483648L; // 2^31
    
    /**
     * Construtor com semente especificada.
     */
    public GeradorAleatorio(long semente) {
        this.semente = semente;
    }
    
    /**
     * Construtor com semente baseada no tempo atual.
     */
    public GeradorAleatorio() {
        this.semente = System.currentTimeMillis();
    }
    
    /**
     * Gera o próximo número aleatório.
     * @return Um número inteiro não-negativo
     */
    public int proximoInt() {
        semente = (MULTIPLICADOR * semente + INCREMENTO) % MODULO;
        return (int) (semente & 0x7FFFFFFF); // Garante valor positivo
    }
    
    /**
     * Gera um número aleatório entre 0 (inclusivo) e limite (exclusivo).
     * @param limite O limite superior (exclusivo)
     * @return Um número entre 0 e limite-1
     */
    public int proximoInt(int limite) {
        if (limite <= 0) {
            throw new IllegalArgumentException("O limite deve ser positivo");
        }
        return proximoInt() % limite;
    }
    
    /**
     * Gera um número aleatório double entre 0.0 (inclusivo) e 1.0 (exclusivo).
     * @return Um número double entre 0.0 e 1.0
     */
    public double proximoDouble() {
        return (double) proximoInt() / MODULO;
    }
    
    /**
     * Redefine a semente do gerador.
     */
    public void redefinirSemente(long novaSemente) {
        this.semente = novaSemente;
    }
}
