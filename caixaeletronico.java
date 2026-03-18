package Aula02atv3;

import java.util.Scanner;

public class caixaeletronico {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		String cpf, senha;
		
		System.out.println("Cadastro");
		System.out.println("Defina o CPF");
		final String cpfuser = ler.next();
		System.out.println("Defina a senha");
		final String senha1 = ler.next();
		
		System.out.println("login");
		System.out.println("Digite seu CPF");
		cpf= ler.next();
		System.out.println("Digite sua senha");
		senha= ler.next();
		if (cpf.equals(cpfuser) && senha.equals(senha1)) {
			System.out.println ("digite o valor");
			double valor= ler.nextDouble();
			if (valor >200) {
				System.out.println("Saldo indisponível");
			} else {
				System.out.println("Saldo disponível");
			}
		} else {
			System.out.println("usuario não encontrado");
		}

	}

}
