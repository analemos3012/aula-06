package Aula02atv3;

import java.util.Scanner;

public class tipotriangulo {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double lado1, lado2, lado3;
		
		System.out.println("informe a medida do lado 1: ");	
		lado1= ler.nextDouble();
		System.out.println("informe a medida do lado 2: ");
	    lado2= ler.nextDouble();
		System.out.println("informe a medida do lado 3:");
		lado3= ler.nextDouble();
		
		
		if (lado1 == lado1 && lado2 == lado3) {
			System.out.println("triangulo é aqui");
		} else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
			System.out.println("o triangulo é isoseles");
		} else {
			System.out.println("o triangulo é escanelo");
		}
		ler.close();
	}
		
	}


