package atividade_banzai;

import java.util.Scanner;


public class Questão3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		   Scanner sc = new Scanner(System.in);
		
		   System.out.print("Nota 1: ");
	        double n1 = sc.nextDouble();
	        
	        System.out.print("Nota 2: ");
	        double n2 = sc.nextDouble();

	        System.out.print("Nota 3: ");
	        double n3 = sc.nextDouble();

	        double media = (n1 + n2 + n3) / 3;
		
	        System.out.printf("Média do aluno: %.2f\n", media);

	        sc.close();
	        
	}

}
