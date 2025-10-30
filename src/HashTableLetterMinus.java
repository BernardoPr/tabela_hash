/**
 * Implementação de tabela hash utilizando função hash por soma de letras -1.
 * A função hash soma o valor ASCII de cada caractere - 1 da string.
 */
public class HashTableLetterMinus extends HashTable {
    
    public HashTableLetterMinus() {
        super("Letra -1");
    }
    
    /**
     * Função hash por soma de letras -1.
     * Soma (valor ASCII - 1) de cada caractere da string.
     */
    @Override
    protected int hash(String key) {
        int sum = 0;
        
        // Soma o valor ASCII - 1 de cada caractere
        for (char c : key.toCharArray()) {
            sum += (int) c - 1;
        }
        
        // Garante valor positivo e aplica módulo
        return Math.abs(sum) % TABLE_SIZE;
    }
}