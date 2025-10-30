# Estruturas de Dados Personalizadas

Esta pasta contém implementações personalizadas de estruturas de dados, **sem utilizar nenhuma estrutura pronta do Java**.

## Estruturas Implementadas

### 1. **Lista.java**
Implementação de uma lista encadeada simples.

**Características:**
- Estrutura baseada em nós encadeados
- Não usa ArrayList, LinkedList ou qualquer estrutura do Java Collections
- Operações implementadas:
  - `adicionar(String)` - Adiciona elemento ao final
  - `buscar(String)` - Busca elemento na lista
  - `remover(String)` - Remove elemento da lista
  - `obter(int)` - Obtém elemento por índice
  - `getTamanho()` - Retorna o tamanho da lista
  - `estaVazia()` - Verifica se está vazia
  - `paraArray()` - Converte para array
  - `limpar()` - Remove todos os elementos

**Uso na Tabela Hash:**
Utilizada para implementar o encadeamento separado (chaining) no tratamento de colisões.

---

### 2. **ListaDinamica.java**
Implementação de uma lista dinâmica com array interno que cresce automaticamente.

**Características:**
- Estrutura baseada em array que redimensiona dinamicamente
- Semelhante ao ArrayList, mas implementada do zero
- Não usa ArrayList ou qualquer estrutura do Java Collections
- Capacidade inicial: 10 elementos
- Redimensiona dobrando a capacidade quando necessário

**Operações implementadas:**
- `adicionar(String)` - Adiciona elemento ao final
- `obter(int)` - Obtém elemento por índice
- `remover(int)` - Remove elemento por índice
- `contem(String)` - Verifica se contém elemento
- `getTamanho()` - Retorna o tamanho
- `estaVazia()` - Verifica se está vazia
- `paraArray()` - Converte para array
- `limpar()` - Remove todos os elementos

**Uso no Projeto:**
Utilizada para armazenar os nomes lidos do arquivo e passá-los para as tabelas hash.

---

### 3. **GeradorAleatorio.java**
Implementação de um gerador de números pseudo-aleatórios.

**Características:**
- Não usa a classe `java.util.Random`
- Implementa o algoritmo LCG (Linear Congruential Generator)
- Semente configurável para reprodutibilidade dos testes
- Parâmetros do LCG:
  - Multiplicador: 1103515245
  - Incremento: 12345
  - Módulo: 2^31

**Operações implementadas:**
- `proximoInt()` - Gera número inteiro aleatório
- `proximoInt(int)` - Gera número entre 0 e limite-1
- `proximoDouble()` - Gera número double entre 0.0 e 1.0
- `redefinirSemente(long)` - Redefine a semente

**Uso no Projeto:**
Utilizada nos testes de performance para selecionar nomes aleatórios durante os testes de busca.

---

## Justificativa

Todas essas estruturas foram implementadas manualmente para **atender ao requisito do trabalho** de não utilizar estruturas prontas do Java. Cada estrutura foi desenvolvida do zero, incluindo:

- Alocação e gerenciamento de memória
- Algoritmos de inserção, busca e remoção
- Redimensionamento dinâmico (quando aplicável)
- Geração de números aleatórios

## Complexidade das Operações

### Lista (Lista Encadeada)
- Inserção no final: O(n)
- Busca: O(n)
- Remoção: O(n)
- Acesso por índice: O(n)

### ListaDinamica (Array Dinâmico)
- Inserção no final: O(1) amortizado
- Busca: O(n)
- Remoção: O(n)
- Acesso por índice: O(1)

### GeradorAleatorio
- Geração de número: O(1)

---

**Nota:** Essas estruturas foram projetadas especificamente para este projeto de tabelas hash e atendem todos os requisitos sem usar estruturas prontas do Java.
