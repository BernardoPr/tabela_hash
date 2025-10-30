import java.io.IOException;
import estruturas.ListaDinamica;

/**
 * Classe principal que coordena a execução dos testes de tabelas hash.
 * 
 * Este programa implementa e compara duas tabelas hash com diferentes funções hash:
 * 1. Hash por Letra +1
 * 2. Hash por Letra -1
 * 
 * O programa mede e compara:
 * - Número de colisões
 * - Tempo de inserção
 * - Tempo de busca
 * - Distribuição das chaves na tabela
 */
public class App {
    private static final String NAMES_FILE = "bin/female_names.txt";
    private static final int EXPECTED_NAMES = 5000;
    
    public static void main(String[] args) {
        try {
            System.out.println("INICIANDO ANÁLISE COMPARATIVA DE TABELAS HASH");
            System.out.println("=".repeat(50));
            System.out.println();
            
            // 1. Leitura do arquivo
            System.out.println("1. LENDO ARQUIVO DE NOMES...");
            ListaDinamica names = FileReaderUtil.readNamesFromFile(NAMES_FILE);
            FileReaderUtil.validateFile(names, EXPECTED_NAMES);
            
            // 2. Criação das tabelas hash
            System.out.println("2. CRIANDO TABELAS HASH...");
            HashTable hashTableLetterPlus = new HashTableLetterPlus();
            HashTable hashTableLetterMinus = new HashTableLetterMinus();
            System.out.println("• Tabela com função hash por Letra +1: Criada");
            System.out.println("• Tabela com função hash por Letra -1: Criada");
            System.out.println();
            
            // 3. Execução dos testes
            System.out.println("3. EXECUTANDO TESTES DE PERFORMANCE...");
            System.out.println("• Testando inserção e busca com função por Letra +1...");
            PerformanceMeasurer.TestResults resultsLetterPlus = 
                PerformanceMeasurer.testHashTable(hashTableLetterPlus, names);
            
            System.out.println("• Testando inserção e busca com função por Letra -1...");
            PerformanceMeasurer.TestResults resultsLetterMinus = 
                PerformanceMeasurer.testHashTable(hashTableLetterMinus, names);
            
            System.out.println("• Testes concluídos!");
            System.out.println();
            
            // 4. Geração do relatório
            System.out.println("4. GERANDO RELATÓRIO FINAL...");
            System.out.println();
            
            PerformanceMeasurer.printReport(resultsLetterPlus, resultsLetterMinus);
            
        } catch (IOException e) {
            System.err.println("ERRO: Não foi possível ler o arquivo de nomes.");
            System.err.println("Verifique se o arquivo '" + NAMES_FILE + "' existe e está acessível.");
            System.err.println("Erro detalhado: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("ERRO INESPERADO: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
