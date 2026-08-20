package main;
import java.util.Scanner;
public class ClasseMain {
	public static void main(String[]args)
	{
		double resultado;
		double entrada;
		Scanner in = new Scanner(System.in);
		
		System.out.println("Insira a temperatura em °C");
		entrada = in.nextDouble();
		resultado = (9 * entrada + 160)/5;
		
		System.out.println(entrada+"°c -> "+resultado+"°f");
	}
}