package main;
import java.util.Scanner;
public class ClassePrincipal {
	public static void main(String[]args)
	{
		double volume;
		double altura;
		double raio;
		Scanner in = new Scanner(System.in);
		
		System.out.println("Informe o raio da lata: ");
		raio = in.nextDouble();
		
		System.out.println("Informe a altura da lata");
		altura = in.nextDouble();
		volume = 3.14159 * (raio*raio) * altura;
		System.out.println("O volume da lata é: "+volume+"cm³");
		in.close();
	}
}