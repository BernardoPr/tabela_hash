package estruturas;

/**
 * Implementação de uma lista dinâmica (semelhante a ArrayList).
 * Não utiliza nenhuma estrutura pronta do Java.
 * Usa um array interno que cresce dinamicamente quando necessário.
 */
public class ListaDinamica {
    private String[] elementos;
    private int tamanho;
    private static final int CAPACIDADE_INICIAL = 10;
    
    /**
     * Construtor - cria uma lista vazia com capacidade inicial.
     */
    public ListaDinamica() {
        this.elementos = new String[CAPACIDADE_INICIAL];
        this.tamanho = 0;
    }
    
    /**
     * Construtor com capacidade especificada.
     */
    public ListaDinamica(int capacidadeInicial) {
        this.elementos = new String[capacidadeInicial];
        this.tamanho = 0;
    }
    
    /**
     * Adiciona um elemento ao final da lista.
     */
    public void adicionar(String elemento) {
        garantirCapacidade();
        elementos[tamanho++] = elemento;
    }
    
    /**
     * Retorna o elemento na posição especificada.
     */
    public String obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        return elementos[indice];
    }
    
    /**
     * Retorna o tamanho da lista.
     */
    public int getTamanho() {
        return tamanho;
    }
    
    /**
     * Verifica se a lista está vazia.
     */
    public boolean estaVazia() {
        return tamanho == 0;
    }
    
    /**
     * Remove o elemento na posição especificada.
     */
    public String remover(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        
        String elementoRemovido = elementos[indice];
        
        // Desloca os elementos à direita uma posição para a esquerda
        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        
        elementos[--tamanho] = null; // Ajuda o garbage collector
        return elementoRemovido;
    }
    
    /**
     * Busca um elemento na lista.
     * @return true se encontrado, false caso contrário
     */
    public boolean contem(String elemento) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Limpa todos os elementos da lista.
     */
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            elementos[i] = null;
        }
        tamanho = 0;
    }
    
    /**
     * Garante que há capacidade suficiente no array.
     * Se necessário, aumenta a capacidade.
     */
    private void garantirCapacidade() {
        if (tamanho >= elementos.length) {
            int novaCapacidade = elementos.length * 2;
            String[] novoArray = new String[novaCapacidade];
            
            // Copia elementos para o novo array
            for (int i = 0; i < elementos.length; i++) {
                novoArray[i] = elementos[i];
            }
            
            elementos = novoArray;
        }
    }
    
    /**
     * Retorna todos os elementos como um array.
     */
    public String[] paraArray() {
        String[] array = new String[tamanho];
        for (int i = 0; i < tamanho; i++) {
            array[i] = elementos[i];
        }
        return array;
    }
    
    /**
     * Retorna uma representação em String da lista.
     */
    @Override
    public String toString() {
        if (tamanho == 0) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanho; i++) {
            sb.append(elementos[i]);
            if (i < tamanho - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
