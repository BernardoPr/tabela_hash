import estruturas.Lista;

/**
 * Classe abstrata que define a estrutura básica de uma tabela hash.
 * Utiliza encadeamento separado (chaining) para tratar colisões.
 */
public abstract class HashTable {
    protected static final int TABLE_SIZE = 32;
    protected Lista[] table;
    protected int collisions;
    protected int[] keyDistribution;
    protected String hashFunction;
    
    public HashTable(String hashFunction) {
        this.table = new Lista[TABLE_SIZE];
        this.collisions = 0;
        this.keyDistribution = new int[TABLE_SIZE];
        this.hashFunction = hashFunction;
        
        // Inicializa todas as listas
        for (int i = 0; i < TABLE_SIZE; i++) {
            table[i] = new Lista();
        }
    }
    
    /**
     * Método abstrato que deve ser implementado pelas classes filhas
     * para definir a função hash específica.
     */
    protected abstract int hash(String key);
    
    /**
     * Insere uma chave na tabela hash.
     */
    public void insert(String key) {
        int index = hash(key);
        
        // Se já existe algum elemento na posição, é uma colisão
        if (!table[index].estaVazia()) {
            collisions++;
        }
        
        table[index].adicionar(key);
        keyDistribution[index]++;
    }
    
    /**
     * Busca uma chave na tabela hash.
     */
    public boolean search(String key) {
        int index = hash(key);
        return table[index].buscar(key);
    }
    
    /**
     * Retorna o número de colisões ocorridas.
     */
    public int getCollisions() {
        return collisions;
    }
    
    /**
     * Retorna a distribuição das chaves na tabela.
     */
    public int[] getKeyDistribution() {
        return keyDistribution.clone();
    }
    
    /**
     * Retorna o nome da função hash utilizada.
     */
    public String getHashFunction() {
        return hashFunction;
    }
    
    /**
     * Retorna o tamanho da tabela.
     */
    public int getTableSize() {
        return TABLE_SIZE;
    }
    
    /**
     * Calcula o fator de carga da tabela.
     */
    public double getLoadFactor() {
        int totalKeys = 0;
        for (int count : keyDistribution) {
            totalKeys += count;
        }
        return (double) totalKeys / TABLE_SIZE;
    }
}