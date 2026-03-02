package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public int quantidade(int n1, int n2, int cont)
	{
		if (n1 == 0) //condicao de parada
		{
			return cont;
		}
		else
		{
			if (n1 % 10 == n2)
			{
				cont = cont + 1;
			}
			return quantidade(n1 / 10, n2, cont); //chamada de passo
		}
	}

}
