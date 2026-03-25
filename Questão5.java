package atividade_banzai;

import java.util.Scanner;

public class Questão5 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		  System.out.print("Digite um número: ");
	        int num = sc.nextInt();
		
	        if (num % 2 == 0) {
	            System.out.println("Par");
	        } else {
	            System.out.println("Ímpar");
	        }

	        sc.close();
	        
	}

}
