package estruturas;

/**
 * Implementação de uma lista encadeada simples.
 * Não utiliza nenhuma estrutura pronta do Java.
 */
public class Lista {
    private No cabeca;
    private int tamanho;
    
    /**
     * Classe interna que representa um nó da lista.
     */
    private class No {
        String valor;
        No proximo;
        
        No(String valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }
    
    /**
     * Construtor - cria uma lista vazia.
     */
    public Lista() {
        this.cabeca = null;
        this.tamanho = 0;
    }
    
    /**
     * Adiciona um elemento ao final da lista.
     */
    public void adicionar(String valor) {
        No novoNo = new No(valor);
        
        if (cabeca == null) {
            cabeca = novoNo;
        } else {
            No atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
        tamanho++;
    }
    
    /**
     * Busca um valor na lista.
     * @return true se o valor foi encontrado, false caso contrário
     */
    public boolean buscar(String valor) {
        No atual = cabeca;
        
        while (atual != null) {
            if (atual.valor != null && atual.valor.equals(valor)) {
                return true;
            }
            atual = atual.proximo;
        }
        
        return false;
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
        return cabeca == null;
    }
    
    /**
     * Retorna o elemento na posição especificada.
     */
    public String obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }
        
        No atual = cabeca;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        
        return atual.valor;
    }
    
    /**
     * Retorna todos os elementos da lista como um array.
     */
    public String[] paraArray() {
        String[] array = new String[tamanho];
        No atual = cabeca;
        int i = 0;
        
        while (atual != null) {
            array[i++] = atual.valor;
            atual = atual.proximo;
        }
        
        return array;
    }
    
    /**
     * Remove todas as ocorrências de um valor da lista.
     * @return true se algum elemento foi removido
     */
    public boolean remover(String valor) {
        if (cabeca == null) {
            return false;
        }
        
        boolean removido = false;
        
        // Remove do início
        while (cabeca != null && cabeca.valor.equals(valor)) {
            cabeca = cabeca.proximo;
            tamanho--;
            removido = true;
        }
        
        // Remove do meio e fim
        No atual = cabeca;
        while (atual != null && atual.proximo != null) {
            if (atual.proximo.valor.equals(valor)) {
                atual.proximo = atual.proximo.proximo;
                tamanho--;
                removido = true;
            } else {
                atual = atual.proximo;
            }
        }
        
        return removido;
    }
    
    /**
     * Limpa todos os elementos da lista.
     */
    public void limpar() {
        cabeca = null;
        tamanho = 0;
    }
}
