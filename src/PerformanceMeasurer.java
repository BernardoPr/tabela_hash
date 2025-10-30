import estruturas.ListaDinamica;
import estruturas.GeradorAleatorio;

/**
 * Classe responsável por medir a performance das tabelas hash.
 * Mede tempo de inserção, tempo de busca, colisões e distribuição.
 */
public class PerformanceMeasurer {
    
    /**
     * Classe interna para armazenar os resultados dos testes.
     */
    public static class TestResults {
        public String hashFunction;
        public long insertionTime;
        public long searchTime;
        public int collisions;
        public int[] keyDistribution;
        public double loadFactor;
        
        public TestResults(String hashFunction, long insertionTime, long searchTime, 
                          int collisions, int[] keyDistribution, double loadFactor) {
            this.hashFunction = hashFunction;
            this.insertionTime = insertionTime;
            this.searchTime = searchTime;
            this.collisions = collisions;
            this.keyDistribution = keyDistribution;
            this.loadFactor = loadFactor;
        }
    }
    
    /**
     * Testa a performance de uma tabela hash com inserção e busca.
     */
    public static TestResults testHashTable(HashTable hashTable, ListaDinamica names) {
        // Teste de inserção
        long startTime = System.nanoTime();
        
        for (int i = 0; i < names.getTamanho(); i++) {
            hashTable.insert(names.obter(i));
        }
        
        long insertionTime = System.nanoTime() - startTime;
        
        // Teste de busca - busca por 1000 nomes aleatórios da lista
        GeradorAleatorio random = new GeradorAleatorio(42); // Seed fixa para reprodutibilidade
        startTime = System.nanoTime();
        
        for (int i = 0; i < 1000; i++) {
            String randomName = names.obter(random.proximoInt(names.getTamanho()));
            hashTable.search(randomName);
        }
        
        long searchTime = System.nanoTime() - startTime;
        
        return new TestResults(
            hashTable.getHashFunction(),
            insertionTime,
            searchTime,
            hashTable.getCollisions(),
            hashTable.getKeyDistribution(),
            hashTable.getLoadFactor()
        );
    }
    
    /**
     * Gera um relatório formatado dos resultados para múltiplas tabelas hash.
     */
    public static void printReport(TestResults... results) {
        if (results.length < 2) {
            System.out.println("ERRO: É necessário pelo menos 2 resultados para comparação.");
            return;
        }
        
        printMultipleReport(results);
    }
    
    /**
     * Gera um relatório formatado dos resultados (versão original para 2 tabelas).
     */
    public static void printReport(TestResults results1, TestResults results2) {
        System.out.println("=".repeat(80));
        System.out.println("              RELATÓRIO COMPARATIVO DE TABELAS HASH");
        System.out.println("=".repeat(80));
        System.out.println();
        
        // Informações gerais
        System.out.println("CONFIGURAÇÃO:");
        System.out.println("• Tamanho da tabela: 32");
        System.out.println("• Método de tratamento de colisões: Encadeamento Separado (Chaining)");
        System.out.println("• Número de nomes inseridos: 5000");
        System.out.println("• Número de buscas testadas: 1000");
        System.out.println();
        
        // Comparação lado a lado
        System.out.printf("%-30s | %-25s | %-25s%n", "MÉTRICA", results1.hashFunction, results2.hashFunction);
        System.out.println("-".repeat(80));
        
        // Colisões
        System.out.printf("%-30s | %-25d | %-25d%n", "Número de Colisões", 
                         results1.collisions, results2.collisions);
        
        // Tempos (convertidos para milissegundos)
        System.out.printf("%-30s | %-25.3f | %-25.3f%n", "Tempo de Inserção (ms)", 
                         results1.insertionTime / 1_000_000.0, results2.insertionTime / 1_000_000.0);
        
        System.out.printf("%-30s | %-25.3f | %-25.3f%n", "Tempo de Busca (ms)", 
                         results1.searchTime / 1_000_000.0, results2.searchTime / 1_000_000.0);
        
        // Fator de carga
        System.out.printf("%-30s | %-25.2f | %-25.2f%n", "Fator de Carga", 
                         results1.loadFactor, results2.loadFactor);
        
        System.out.println();
        
        // Distribuição detalhada
        printDistributionReport(results1);
        System.out.println();
        printDistributionReport(results2);
        
        // Análise comparativa
        System.out.println();
        System.out.println("ANÁLISE COMPARATIVA:");
        System.out.println("-".repeat(50));
        
        // Colisões
        if (results1.collisions < results2.collisions) {
            System.out.printf("• %s teve %d colisões a menos que %s%n", 
                             results1.hashFunction, results2.collisions - results1.collisions, results2.hashFunction);
        } else if (results2.collisions < results1.collisions) {
            System.out.printf("• %s teve %d colisões a menos que %s%n", 
                             results2.hashFunction, results1.collisions - results2.collisions, results1.hashFunction);
        } else {
            System.out.println("• Ambas as funções tiveram o mesmo número de colisões");
        }
        
        // Tempo de inserção
        if (results1.insertionTime < results2.insertionTime) {
            double improvement = ((double)(results2.insertionTime - results1.insertionTime)) / results2.insertionTime * 100;
            System.out.printf("• %s foi %.1f%% mais rápida na inserção%n", results1.hashFunction, improvement);
        } else if (results2.insertionTime < results1.insertionTime) {
            double improvement = ((double)(results1.insertionTime - results2.insertionTime)) / results1.insertionTime * 100;
            System.out.printf("• %s foi %.1f%% mais rápida na inserção%n", results2.hashFunction, improvement);
        }
        
        // Tempo de busca
        if (results1.searchTime < results2.searchTime) {
            double improvement = ((double)(results2.searchTime - results1.searchTime)) / results2.searchTime * 100;
            System.out.printf("• %s foi %.1f%% mais rápida na busca%n", results1.hashFunction, improvement);
        } else if (results2.searchTime < results1.searchTime) {
            double improvement = ((double)(results1.searchTime - results2.searchTime)) / results1.searchTime * 100;
            System.out.printf("• %s foi %.1f%% mais rápida na busca%n", results2.hashFunction, improvement);
        }
        
        System.out.println();
        System.out.println("=".repeat(80));
    }
    
    /**
     * Imprime o relatório de distribuição para uma tabela hash.
     */
    private static void printDistributionReport(TestResults results) {
        System.out.printf("DISTRIBUIÇÃO DE CHAVES - %s:%n", results.hashFunction);
        System.out.println("-".repeat(50));
        
        int emptySlots = 0;
        int maxKeys = 0;
        int minKeys = Integer.MAX_VALUE;
        
        for (int i = 0; i < results.keyDistribution.length; i++) {
            int count = results.keyDistribution[i];
            System.out.printf("Posição %2d: %4d chaves%n", i, count);
            
            if (count == 0) {
                emptySlots++;
            } else {
                maxKeys = Math.max(maxKeys, count);
                minKeys = Math.min(minKeys, count);
            }
        }
        
        System.out.printf("%nResumo da distribuição:%n");
        System.out.printf("• Posições vazias: %d (%.1f%%)%n", emptySlots, (emptySlots / 32.0) * 100);
        System.out.printf("• Máximo de chaves em uma posição: %d%n", maxKeys);
        if (minKeys != Integer.MAX_VALUE) {
            System.out.printf("• Mínimo de chaves em uma posição: %d%n", minKeys);
        }
    }
    
    /**
     * Relatório para múltiplas funções hash.
     */
    private static void printMultipleReport(TestResults[] results) {
        System.out.println("=".repeat(100));
        System.out.println("                    RELATÓRIO COMPARATIVO DE MÚLTIPLAS TABELAS HASH");
        System.out.println("=".repeat(100));
        System.out.println();
        
        // Informações gerais
        System.out.println("CONFIGURAÇÃO:");
        System.out.println("• Tamanho da tabela: 32");
        System.out.println("• Método de tratamento de colisões: Encadeamento Separado (Chaining)");
        System.out.println("• Número de nomes inseridos: " + (int)results[0].loadFactor * 32 / results[0].loadFactor);
        System.out.println("• Número de buscas testadas: 1000");
        System.out.println();
        
        // Cabeçalho da tabela
        System.out.printf("%-25s", "MÉTRICA");
        for (TestResults result : results) {
            System.out.printf(" | %-22s", result.hashFunction);
        }
        System.out.println();
        System.out.println("-".repeat(25 + results.length * 25));
        
        // Colisões
        System.out.printf("%-25s", "Colisões");
        for (TestResults result : results) {
            System.out.printf(" | %-22d", result.collisions);
        }
        System.out.println();
        
        // Tempos de inserção
        System.out.printf("%-25s", "Inserção (ms)");
        for (TestResults result : results) {
            System.out.printf(" | %-22.3f", result.insertionTime / 1_000_000.0);
        }
        System.out.println();
        
        // Tempos de busca
        System.out.printf("%-25s", "Busca (ms)");
        for (TestResults result : results) {
            System.out.printf(" | %-22.3f", result.searchTime / 1_000_000.0);
        }
        System.out.println();
        
        // Fator de carga
        System.out.printf("%-25s", "Fator de Carga");
        for (TestResults result : results) {
            System.out.printf(" | %-22.2f", result.loadFactor);
        }
        System.out.println();
        System.out.println();
        
        // Distribuição individual de cada função
        for (TestResults result : results) {
            printDistributionReport(result);
            System.out.println();
        }
        
        // Análise comparativa
        System.out.println("ANÁLISE COMPARATIVA:");
        System.out.println("-".repeat(60));
        
        // Menor número de colisões
        TestResults minCollisions = results[0];
        for (TestResults result : results) {
            if (result.collisions < minCollisions.collisions) {
                minCollisions = result;
            }
        }
        System.out.printf("• Menor número de colisões: %s (%d colisões)%n", 
                         minCollisions.hashFunction, minCollisions.collisions);
        
        // Inserção mais rápida
        TestResults fastestInsertion = results[0];
        for (TestResults result : results) {
            if (result.insertionTime < fastestInsertion.insertionTime) {
                fastestInsertion = result;
            }
        }
        System.out.printf("• Inserção mais rápida: %s (%.3f ms)%n", 
                         fastestInsertion.hashFunction, fastestInsertion.insertionTime / 1_000_000.0);
        
        // Busca mais rápida
        TestResults fastestSearch = results[0];
        for (TestResults result : results) {
            if (result.searchTime < fastestSearch.searchTime) {
                fastestSearch = result;
            }
        }
        System.out.printf("• Busca mais rápida: %s (%.3f ms)%n", 
                         fastestSearch.hashFunction, fastestSearch.searchTime / 1_000_000.0);
        
        System.out.println();
        System.out.println("=".repeat(100));
    }
}