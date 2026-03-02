package view;
import javax.swing.JOptionPane;

import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int n1, n2, cont = 0;
		do
		{
			n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número: "));
			if (n1 < 10 || n1 > 999999)
			{
				JOptionPane.showMessageDialog(null, "VALOR INVÁLIDO!");
			}
		}
		while(n1 < 10 || n1 > 999999);
		do
		{
			n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número: "));
			if (n2 < 0 || n2 > 9)
			{
				JOptionPane.showMessageDialog(null, "VALOR INVÁLIDO!");
			}
		}
		while(n2 < 0 || n2 > 9);
		System.out.println("" + n2 + " aparece " + operacao.quantidade(n1, n2, cont) + " vezes em " + n1);

	}

}
