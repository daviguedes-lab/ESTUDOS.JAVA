package atividade_banzai;

import java.time.LocalDate;
import java.util.Scanner;


public class Questão7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    Scanner sc = new Scanner(System.in);

	    System.out.print("Ano de nascimento: ");
        int ano = sc.nextInt();

        int anoAtual = LocalDate.now().getYear();

        int idade = anoAtual - ano;

        System.out.println("Idade: " + idade);

        sc.close();
		
	}

}
