package Aula02atv3;

import java.util.Scanner;

public class numeromaiorquetres {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int a, b, c;
		
		System.out.print("Digite o primeiro número: ");
		a = sc.nextInt();
		
		System.out.print("Digite o sugundo número: ");
		b = sc.nextInt();
		
		System.out.print("Digite o terceiro número: ");
		c = sc.nextInt();
		
		int maior = a;
		
		if (b> maior) {
			maior = b;
		}
		if (c>maior) {
			maior = c;
		}
if (c > maior) {
	maior = c;
}

System.out.println("O maior número é:" + maior);

sc.close();

    }
}
