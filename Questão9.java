package atividade_banzai;

import java.time.LocalDate;
import java.util.Scanner;

public class Questão9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner sc = new Scanner(System.in);
	
		 System.out.print("Ano de nascimento: ");
	        int ano = sc.nextInt();

	        int idade = LocalDate.now().getYear() - ano;

	        System.out.println("Idade: " + idade);

	        sc.close();
		
	}

}
