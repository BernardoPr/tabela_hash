# Implementação de Tabelas Hash com Diferentes Funções Hash

Este projeto implementa e compara duas tabelas hash com diferentes funções hash em Java, utilizando Programação Orientada a Objetos (POO) e **estruturas de dados personalizadas** (sem usar estruturas prontas do Java).

## 📁 Estrutura do Projeto

```
Tabela_Hash/
├── README.md
├── bin/                                # Arquivos compilados
│   ├── female_names.txt                # Arquivo de dados
│   └── estruturas/                     # Classes compiladas
├── lib/
└── src/
    ├── App.java                        # Classe principal
    ├── HashTable.java                  # Classe abstrata base
    ├── HashTableLetterPlus.java        # Implementação com hash por letra +1
    ├── HashTableLetterMinus.java       # Implementação com hash por letra -1
    ├── PerformanceMeasurer.java        # Classe para medição de performance
    ├── FileReaderUtil.java             # Utilitário para leitura de arquivos
    └── estruturas/                     # Estruturas de dados personalizadas
        ├── Lista.java                  # Lista encadeada
        ├── ListaDinamica.java          # Lista dinâmica (array dinâmico)
        ├── GeradorAleatorio.java       # Gerador de números aleatórios
        └── README.md                   # Documentação das estruturas
```

## 🎯 Objetivo

Comparar duas funções hash diferentes em termos de:
- **Número de colisões**
- **Tempo de inserção e busca**
- **Distribuição das chaves na tabela**

## ⚠️ Importante: Sem Estruturas Prontas do Java

Este projeto **NÃO utiliza nenhuma estrutura pronta do Java**. Todas as estruturas de dados foram implementadas manualmente:

- ❌ Não usa `ArrayList`, `LinkedList`, `List`, `Vector`
- ❌ Não usa `Random`
- ❌ Não usa `Collections` ou qualquer classe do pacote `java.util` (exceto I/O)
- ✅ Usa **estruturas personalizadas** na pasta `estruturas/`

## 🔧 Configurações

- **Tamanho da tabela**: 32 posições
- **Método de tratamento de colisões**: Encadeamento Separado (Chaining)
- **Dados de teste**: 5000 nomes femininos
- **Testes de busca**: 1000 buscas aleatórias

## 🧮 Funções Hash Implementadas

### 1. Hash por Letra +1
```java
h(k) = (Σ(ASCII(char) + 1)) mod 32
```
- Soma o valor ASCII de cada caractere + 1
- Aplica módulo pelo tamanho da tabela (32)
- Método simples baseado na soma de caracteres

### 2. Hash por Letra -1
```java
h(k) = (Σ(ASCII(char) - 1)) mod 32
```
- Soma o valor ASCII de cada caractere - 1
- Aplica módulo pelo tamanho da tabela (32)
- Variação complementar à função Letra +1

## 📦 Estruturas de Dados Personalizadas

Todas as estruturas foram implementadas do zero, sem usar classes do `java.util`:

### 1. **Lista.java** - Lista Encadeada
- Implementação baseada em nós encadeados
- Usada para tratamento de colisões (chaining)
- Operações: adicionar, buscar, remover, obter por índice

### 2. **ListaDinamica.java** - Array Dinâmico
- Implementação similar ao ArrayList
- Array interno que redimensiona automaticamente
- Usada para armazenar os nomes lidos do arquivo
- Capacidade inicial: 10, cresce dobrando quando necessário

### 3. **GeradorAleatorio.java** - Gerador de Números Aleatórios
- Implementação do algoritmo LCG (Linear Congruential Generator)
- Substitui `java.util.Random`
- Usada nos testes de performance para seleção aleatória
- Semente configurável para reprodutibilidade

## 🏗️ Arquitetura POO

### Classe Abstrata `HashTable`
- Define a estrutura comum das tabelas hash
- Implementa métodos de inserção, busca e estatísticas
- Usa `Lista` personalizada para encadeamento
- Força implementação da função hash nas classes filhas

### Classes Concretas
- `HashTableLetterPlus`: Implementa hash por soma de letras +1
- `HashTableLetterMinus`: Implementa hash por soma de letras -1

### Utilitários
- `PerformanceMeasurer`: Mede e compara performance (usa `GeradorAleatorio`)
- `FileReaderUtil`: Lê arquivo de nomes (usa `ListaDinamica`)

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- O arquivo `female_names.txt` deve estar em `bin/female_names.txt`

### Compilação
```bash
# Na pasta raiz do projeto
javac -d bin src/*.java src/estruturas/*.java
```

### Execução
```bash
# Na pasta raiz do projeto
java -cp bin App
```

### 📝 Observações
- O programa busca o arquivo em `bin/female_names.txt`
- Todas as classes devem ser compiladas na pasta `bin/`
- As estruturas personalizadas estão no pacote `estruturas`

## 📊 Exemplo de Resultados

```
INICIANDO ANÁLISE COMPARATIVA DE TABELAS HASH
==================================================

1. LENDO ARQUIVO DE NOMES...
Arquivo lido com sucesso!
• Nomes encontrados: 5000
• Nomes esperados: 5000
• Primeiros 5 nomes: Mary, Patricia, Linda, Barbara, Elizabeth

2. CRIANDO TABELAS HASH...
• Tabela com função hash por Letra +1: Criada
• Tabela com função hash por Letra -1: Criada

3. EXECUTANDO TESTES DE PERFORMANCE...
• Testando inserção e busca com função por Letra +1...
• Testando inserção e busca com função por Letra -1...
• Testes concluídos!

4. GERANDO RELATÓRIO FINAL...

================================================================================
              RELATÓRIO COMPARATIVO DE TABELAS HASH
================================================================================

CONFIGURAÇÃO:
• Tamanho da tabela: 32
• Método de tratamento de colisões: Encadeamento Separado (Chaining)
• Número de nomes inseridos: 5000
• Número de buscas testadas: 1000

MÉTRICA                        | Letra +1                  | Letra -1
--------------------------------------------------------------------------------
Número de Colisões             | 4969                      | 4969
Tempo de Inserção (ms)         | 2.419                     | 4.129
Tempo de Busca (ms)            | 1.927                     | 5.667
Fator de Carga                 | 156.28                    | 156.28

ANÁLISE COMPARATIVA:
--------------------------------------------------
• Ambas as funções tiveram o mesmo número de colisões
• Letra +1 foi 41.4% mais rápida na inserção
• Letra +1 foi 66.0% mais rápida na busca
```

## 📈 Análise dos Resultados

### Colisões
- **Ambas as funções** tiveram o mesmo número de colisões (4969)
- Com fator de carga alto (156,28), colisões são inevitáveis
- A diferença entre +1 e -1 não afeta significativamente a distribuição

### Performance
- **Letra +1** é consistentemente mais rápida tanto na inserção quanto na busca
- A diferença de performance pode estar relacionada à distribuição específica dos dados
- Com fator de carga tão alto, a performance é dominada pelo encadeamento

### Distribuição das Chaves
- Ambas distribuem de forma similar devido à natureza dos dados (nomes)
- Posições mais utilizadas concentram mais colisões
- Distribuição não uniforme esperada devido ao alto fator de carga

## 🔍 Considerações Técnicas

### Alto Fator de Carga
- Com 5000 elementos em 32 posições, o fator de carga é ~156
- Isso resulta em muitas colisões independente da função hash
- Em aplicações reais, seria recomendado redimensionar a tabela (Load Factor > 0.75)

### Encadeamento Separado (Chaining)
- Método robusto para tratamento de colisões
- Performance degradada com alto fator de carga
- Cada posição vira uma lista longa, tornando buscas mais lentas
- Alternativas: endereçamento aberto, hash duplo

### Estruturas Personalizadas
- Todas implementadas do zero sem usar `java.util`
- Lista encadeada para chaining
- Array dinâmico para armazenamento de nomes
- Gerador aleatório próprio para testes

## 📋 Requisitos Atendidos

✅ **POO**: Classes abstratas e herança  
✅ **Duas funções hash**: Letra +1 e Letra -1  
✅ **Tratamento de colisões**: Encadeamento separado  
✅ **Leitura de arquivo**: 5000 nomes  
✅ **Medição de colisões**: Contabilização completa  
✅ **Medição de tempo**: Inserção e busca (nanosegundos)  
✅ **Distribuição**: Análise detalhada por posição  
✅ **Relatório comparativo**: Console formatado  
✅ **Sem estruturas prontas**: Implementações personalizadas na pasta `estruturas/`

## 🎓 Conceitos Aplicados

- **Programação Orientada a Objetos** (Herança, Abstração, Encapsulamento)
- **Estruturas de Dados** (Hash Tables, Listas Encadeadas, Arrays Dinâmicos)
- **Algoritmos de Hash** (Funções baseadas em caracteres)
- **Análise de Complexidade** (Medição de tempo e colisões)
- **Tratamento de Colisões** (Encadeamento separado)
- **Medição de Performance** (Tempo de inserção e busca)
- **Implementação de Estruturas Básicas** (Sem usar bibliotecas prontas)

## 👨‍💻 Autor

**Bernardo**
- GitHub: [@BernardoPr](https://github.com/BernardoPr)
- Repositório: [tabela_hash](https://github.com/BernardoPr/tabela_hash)

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos.

---

**Nota**: Este projeto demonstra a implementação completa de tabelas hash sem utilizar estruturas prontas do Java, evidenciando o entendimento profundo das estruturas de dados e algoritmos envolvidos.

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
