# Implementação de Tabelas Hash com Diferentes Funções Hash

Este projeto implementa e compara duas tabelas hash com diferentes funções hash em Java, utilizando Programação Orientada a Objetos (POO).

## 📁 Estrutura do Projeto

```
Tabela_Hash/
├── README.md
├── lib/
└── src/
    ├── App.java                        # Classe principal
    ├── HashTable.java                  # Classe abstrata base
    ├── HashTableDivision.java          # Implementação com hash por divisão
    ├── HashTableMultiplication.java    # Implementação com hash por multiplicação
    ├── HashTableLetterPlus.java        # Implementação com hash por letra +1
    ├── HashTableLetterMinus.java       # Implementação com hash por letra -1
    ├── PerformanceMeasurer.java        # Classe para medição de performance
    ├── FileReaderUtil.java             # Utilitário para leitura de arquivos
    └── female_names.txt                # Arquivo com 5000+ nomes femininos
```

## 🎯 Objetivo

Comparar duas funções hash diferentes em termos de:
- **Número de colisões**
- **Tempo de inserção e busca**
- **Distribuição das chaves na tabela**

## 🔧 Configurações

- **Tamanho da tabela**: 32 posições
- **Método de tratamento de colisões**: Encadeamento Separado (Chaining)
- **Dados de teste**: 5000+ nomes femininos
- **Testes de busca**: 1000 buscas aleatórias

## 🧮 Funções Hash Implementadas

### 1. Hash por Divisão Simples
```java
h(k) = |k| mod m
```
- Converte a string em inteiro usando `hashCode()`
- Aplica módulo pelo tamanho da tabela (32)
- Método mais simples e direto

### 2. Hash por Multiplicação (Razão Áurea)
```java
h(k) = floor(m * (k * A mod 1))
```
- Utiliza constante A = 0.6180339887 (baseada na razão áurea)
- Oferece melhor distribuição teórica
- Mais complexo computacionalmente

### 3. Hash por Letra +1
```java
h(k) = |Σ(ASCII(char) + 1)| mod m
```
- Para cada caractere da string, soma (valor ASCII + 1)
- Aplica módulo pelo tamanho da tabela
- Variação simples baseada em soma de caracteres

### 4. Hash por Letra -1
```java
h(k) = |Σ(ASCII(char) - 1)| mod m
```
- Para cada caractere da string, soma (valor ASCII - 1)
- Aplica módulo pelo tamanho da tabela
- Variação complementar à função Letra +1

## 🏗️ Arquitetura POO

### Classe Abstrata `HashTable`
- Define a estrutura comum das tabelas hash
- Implementa métodos de inserção, busca e estatísticas
- Força implementação da função hash nas classes filhas

### Classes Concretas
- `HashTableDivision`: Implementa hash por divisão
- `HashTableMultiplication`: Implementa hash por multiplicação  
- `HashTableLetterPlus`: Implementa hash por soma de letras +1
- `HashTableLetterMinus`: Implementa hash por soma de letras -1

### Utilitários
- `PerformanceMeasurer`: Mede e compara performance
- `FileReaderUtil`: Lê arquivo de nomes

## 🚀 Como Executar

### Opção 1: Scripts Automáticos (Windows)
```batch
# Para compilar
compilar.bat

# Para executar
executar.bat
```

### Opção 2: Linha de Comando

#### Compilação
```bash
cd src
javac *.java
```

#### Execução (da pasta src)
```bash
java App
```

#### Execução (da pasta raiz do projeto)
```bash
java -cp src App
```

### 📝 Observações
- O programa detecta automaticamente a localização do arquivo `female_names.txt`
- Funciona executando tanto da pasta `src` quanto da pasta raiz do projeto
- Em caso de erro de localização do arquivo, o programa mostra os caminhos testados

## 📊 Exemplo de Resultados

```
====================================================================================================
                    RELATÓRIO COMPARATIVO DE MÚLTIPLAS TABELAS HASH
====================================================================================================

CONFIGURAÇÃO:
• Tamanho da tabela: 32
• Método de tratamento de colisões: Encadeamento Separado (Chaining)
• Número de nomes inseridos: 5001
• Número de buscas testadas: 1000

MÉTRICA                   | Divisão Simples        | Multiplicação (Razão Áurea) | Letra +1               | Letra -1              
---------------------------------------------------------------------------------------------------------
Colisões                  | 4969                   | 4969                   | 4969               | 4969                  
Inserção (ms)             | 2,256                  | 2,365                  | 2,419              | 4,129
Busca (ms)                | 4,198                  | 1,891                  | 1,927              | 5,667                 
Fator de Carga            | 156,28                 | 156,28                 | 156,28             | 156,28                

ANÁLISE COMPARATIVA:
------------------------------------------------------------
• Menor número de colisões: Todas empatadas (4969 colisões)
• Inserção mais rápida: Divisão Simples (2,256 ms)
• Busca mais rápida: Multiplicação (Razão Áurea) (1,891 ms)
```

## 📈 Análise dos Resultados

### Colisões
- **Todas as 4 funções** tiveram **4969 colisões** em 5001 inserções
- Com fator de carga alto (156,28), colisões são inevitáveis independente da função
- O número idêntico de colisões indica comportamento similar no tratamento

### Performance de Inserção
1. **Divisão Simples**: 2,256 ms (mais rápida)
2. **Multiplicação**: 2,365 ms  
3. **Letra +1**: 2,419 ms
4. **Letra -1**: 4,129 ms (mais lenta - 83% mais lenta que Divisão)

### Performance de Busca
1. **Multiplicação**: 1,891 ms (mais rápida)
2. **Letra +1**: 1,927 ms (1,9% mais lenta)
3. **Divisão**: 4,198 ms
4. **Letra -1**: 5,667 ms (mais lenta - 200% mais lenta que Multiplicação)

### Distribuição das Chaves
- **Divisão**: Variação de 133 a 181 chaves (diferença: 48)
- **Multiplicação**: Variação de 128 a 190 chaves (diferença: 62)
- **Letra +1**: Variação de 132 a 183 chaves (diferença: 51)  
- **Letra -1**: Variação de 127 a 183 chaves (diferença: 56)

### Conclusões
- **Melhor para inserção**: Divisão Simples (simplicidade computacional)
- **Melhor para busca**: Multiplicação (distribuição otimizada)
- **Função Letra +1**: Desempenho equilibrado, boa alternativa
- **Função Letra -1**: Pior desempenho geral, provavelmente devido à distribuição menos favorável

## 🔍 Considerações Técnicas

### Alto Fator de Carga
- Com 5001 elementos em 32 posições, o fator de carga é ~156
- Isso resulta em muitas colisões independente da função hash
- Em aplicações reais, seria recomendado redimensionar a tabela

### Encadeamento Separado
- Método robusto para tratamento de colisões
- Performance degradada com alto fator de carga
- Alternativas: endereçamento aberto, hash duplo

### Funções Hash
- Ambas apresentam distribuição aceitável
- Divisão simples: mais rápida, adequada para casos simples
- Multiplicação: melhor distribuição teórica, útil em casos específicos

## 📋 Requisitos Atendidos

✅ **POO**: Classes abstratas e herança  
✅ **Duas funções hash**: Divisão e Multiplicação  
✅ **Tratamento de colisões**: Encadeamento separado  
✅ **Leitura de arquivo**: 5000+ nomes  
✅ **Medição de colisões**: Contabilização completa  
✅ **Medição de tempo**: Inserção e busca  
✅ **Distribuição**: Análise por posição  
✅ **Relatório comparativo**: Console formatado  

## 🎓 Conceitos Aplicados

- **Programação Orientada a Objetos**
- **Estruturas de Dados (Hash Tables)**
- **Algoritmos de Hash**
- **Análise de Complexidade**
- **Tratamento de Colisões**
- **Medição de Performance**

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
