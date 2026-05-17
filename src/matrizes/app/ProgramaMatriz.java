package matrizes.app;

import matrizes.service.MatrizService;
import javax.swing.JOptionPane;
import java.lang.Thread;

public class ProgramaMatriz {

	public static void main(String[] args) throws InterruptedException {

		// Mensagem de interação com o usuário, informando o que será feito durante a
		// execução do programa.

		JOptionPane.showMessageDialog(null,
				"Olá, neste progama vamos inserir valores em duas tabelas e depois realizaremos a soma deles");

		// Inicializa o objeto progama.
		MatrizService progama = new MatrizService();

		// acionamento dos metodos criados no pacote service para o funcionamento do
		// progama, com um pequeno delay para parecer que o computador esta pensando.
		int[][] matrizA = progama.criarMatrizA();
		Thread.sleep(500);
		int[][] matrizB = progama.criarMatrizB();
		Thread.sleep(500);
		int[][] somaMatrizes = progama.somar(matrizA, matrizB);
		Thread.sleep(500);
		progama.exibirValor(matrizA, matrizB, somaMatrizes);

		// Mensagem final de interação com o usuário finalizando a experiência.
		JOptionPane.showMessageDialog(null, "Obrigado por usar o programa, até a próxima!");
	}

}
