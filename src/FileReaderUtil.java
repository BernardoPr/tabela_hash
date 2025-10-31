import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import estruturas.ListaDinamica;

/**
 * Classe utilitária para leitura do arquivo de nomes.
 */
public class FileReaderUtil {
    
    /**
     * Lê o arquivo de nomes e retorna uma lista com todos os nomes.
     * Tenta buscar o arquivo em múltiplos locais.
     * 
     * @param fileName Nome do arquivo (ex: "female_names.txt")
     * @return Lista contendo todos os nomes do arquivo
     * @throws IOException Se ocorrer erro na leitura do arquivo
     */
    public static ListaDinamica readNamesFromFile(String fileName) throws IOException {
        // Locais onde tentar buscar o arquivo
        String[] possiblePaths = {
            "bin/" + fileName,
            "src/" + fileName,
            fileName
        };
        
        // Tenta cada caminho possível
        for (String path : possiblePaths) {
            File file = new File(path);
            if (file.exists()) {
                System.out.println("• Arquivo encontrado em: " + path);
                return readFile(path);
            }
        }
        
        // Se não encontrou em nenhum local, lança exceção
        throw new IOException("Arquivo '" + fileName + "' não encontrado em nenhum dos locais: bin/, src/, ou diretório atual");
    }
    
    /**
     * Método auxiliar para ler o arquivo.
     */
    private static ListaDinamica readFile(String filePath) throws IOException {
        ListaDinamica names = new ListaDinamica();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    names.adicionar(line);
                }
            }
        }
        
        return names;
    }
    
    /**
     * Valida se o arquivo foi lido corretamente.
     * 
     * @param names Lista de nomes lidos
     * @param expectedSize Número esperado de nomes
     */
    public static void validateFile(ListaDinamica names, int expectedSize) {
        System.out.printf("Arquivo lido com sucesso!%n");
        System.out.printf("• Nomes encontrados: %d%n", names.getTamanho());
        System.out.printf("• Nomes esperados: %d%n", expectedSize);
        
        if (names.getTamanho() != expectedSize) {
            System.out.printf("⚠️  AVISO: Número de nomes difere do esperado!%n");
        }
        
        // Mostra alguns exemplos
        System.out.printf("• Primeiros 5 nomes: ");
        for (int i = 0; i < Math.min(5, names.getTamanho()); i++) {
            System.out.printf("%s", names.obter(i));
            if (i < Math.min(4, names.getTamanho() - 1)) {
                System.out.printf(", ");
            }
        }
        System.out.println();
        System.out.println();
    }
}