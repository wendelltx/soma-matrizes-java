# Soma de Matrizes em Java

## Descrição
Este programa em Java realiza a leitura de duas matrizes de tamanho 2x2 compostas por números inteiros e calcula a soma entre elas.
- **Regra:** `Resultado[i][j] = MatrizA[i][j] + MatrizB[i][j]`
- **Diferenciais:**
  - Validação de entrada: Impede erros caso o usuário digite letras ou caracteres inválidos.
  - Interface Gráfica: Utiliza `JOptionPane` para todas as interações de entrada e saída.
  - Organização: Código dividido em pacotes (`app` e `service`) seguindo boas práticas.

## Como executar
1. Abra o projeto em sua IDE.
2. Compile o programa.
3. Execute a classe principal `ProgramaMatriz.java` localizada no pacote `matrizes.app`.

## Exemplo de uso
**Entrada:**
- Matriz A: `[[1, 2], [3, 4]]`
- Matriz B: `[[5, 6], [7, 8]]`

**Saída:**
```text
Matriz A:
1   2
3   4

Matriz B:
5   6
7   8

Soma das Matrizes:
6   8
10  12
```

## Tecnologias utilizadas
- Java (JDK 21+)
- Biblioteca Swing (JOptionPane)

## Autor
Wendell Teixeira