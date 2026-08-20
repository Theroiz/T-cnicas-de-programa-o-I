package main;
import java.util.Scanner;
public class ClasseMain {
	public static void main(String[]args)
	{
		double salario;
		double salarioMinimo = 1621.00;
		Scanner in = new Scanner(System.in);
		
		System.out.println("Informe o seu salario");
		salario = in.nextDouble();
		System.out.println("Seu salario é equivalente a "+Math.round(salarioMinimo/salarioMinimo)+" salarios minimos\nSeu salario: R$"+salario+"\nSalario Minimo: R$"+salarioMinimo);
		in.close();
	}
}