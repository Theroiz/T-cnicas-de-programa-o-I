package main;
import java.util.Scanner;
public class ClasseMain {
	public static void main(String[]args)
	{
		float val1,val2;
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Insira o primeiro valor: ");
		val1 = in.nextFloat();
		System.out.println("Insira o segundo valor: ");
		val2 = in.nextFloat();
		
		System.out.println("A media dos valores informados é: "+((val1+val2)/2));
		in.close();
	}
}