package main;
import java.util.Scanner;
public class ClassePrincipal {
	public static void main(String[]args)
	{
		String nome;
		double valor;
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Insira o nome do produto: ");
		nome = in.nextLine();
		
		System.out.println("Insira o valor do produto: ");
		valor = in.nextInt();
		
//		System.out.println("Produto: "+nome+"\n Valor com 9% de reajuste: "+valor+(valor*0.09));
		
		System.out.printf("O produto %s passou a custar %.2f (apos 9%% de ajuste)", nome, valor+(valor*0.09));
		in.close();
	}
}