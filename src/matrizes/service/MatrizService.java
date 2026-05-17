package matrizes.service;

import javax.swing.JOptionPane;

public class MatrizService {

    /*
     * Metodo do tipo inteiro que realiza a criação da matriz A. Ele utiliza 2 laços
     * de reperição for para percorrer a matriz solictando o valor ao usuario
     * O laço while é utilizado para validar os dados inseridos, caso sejainserido
     * um dado errado ou o progama seja fechado ele devolve uma mensagem de erro e
     * retorna o loop para que o usuario possa inserir o valor novamente
     * Após isso ele retorna a matriz criada
     */

    public int[][] criarMatrizA() {
        int[][] matrizA = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                boolean entradaValida = false;
                while (!entradaValida) {
                    try {
                        String entrada = JOptionPane
                                .showInputDialog("Matriz A\nDigite o valor para [" + i + "][" + j + "]:");

                        if (entrada == null) {
                            JOptionPane.showMessageDialog(null, "Operação cancelada pelo usuário.");
                            System.exit(0);
                        }

                        matrizA[i][j] = Integer.parseInt(entrada);
                        entradaValida = true;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Erro: Digite apenas números inteiros!", "Entrada Inválida",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
        return matrizA;
    }

    /*
     * Metodo do tipo inteiro que realiza a criação da matriz B. Ele utiliza 2 laços
     * de reperição for para percorrer a matriz solictando o valor ao usuario
     * O laço while é utilizado para validar os dados inseridos, caso sejainserido
     * um dado errado ou o progama seja fechado ele devolve uma mensagem de erro e
     * retorna o loop para que o usuario possa inserir o valor novamente
     * Após isso ele retorna a matriz criada
     */

    public int[][] criarMatrizB() {
        int[][] matrizB = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                boolean entradaValida = false;
                while (!entradaValida) {
                    try {
                        String entrada = JOptionPane
                                .showInputDialog("Matriz B\nDigite o valor para [" + i + "][" + j + "]:");

                        if (entrada == null) {
                            JOptionPane.showMessageDialog(null, "Operação cancelada pelo usuário.");
                            System.exit(0);
                        }

                        matrizB[i][j] = Integer.parseInt(entrada);
                        entradaValida = true;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Erro: Digite apenas números inteiros!", "Entrada Inválida",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
        return matrizB;
    }

    /*
     * Metodo do tipo inteiro que realiza a soma entre as matrizes A e B.
     * Ele utiliza 2 laços de repetição for para percorrer as matrizes realizando e
     * salvando a soma na matriz somaMatrizes.
     * Depois ele retorna o valor da soma
     */

    public int[][] somar(int matrizA[][], int[][] matrizB) {
        int[][] somaMatrizes = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                somaMatrizes[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
        return somaMatrizes;
    }

    /*
     * Metdo sem retorno que serve apenas para exibir cada matriz digitada pelo
     * usuario e a soma delas
     * Para que assim ele possa verificar se a soma esta correta
     */

    public void exibirValor(int[][] matrizA, int[][] matrizB, int[][] somaMatrizes) {
        String saida = "Matriz A:\n" + formatarMatriz(matrizA);
        saida += "\nMatriz B:\n" + formatarMatriz(matrizB);
        saida += "\nSoma das Matrizes:\n" + formatarMatriz(somaMatrizes);
        JOptionPane.showMessageDialog(null, saida);
    }

    /*
     * Metodo privado criado apenas para formatar a matriz, sendo utilizado para
     * melhorar a exibição no metodo acima.
     * Ele percorre toda matriz salvando cada valor em uma String e retorna a String
     * formatada para exibição
     */

    private String formatarMatriz(int[][] matriz) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                sb.append(matriz[i][j] + " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
