package atividade_banzai;

import java.util.Scanner;

public class Questão8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("Valor em reais: ");
	        double reais = sc.nextDouble();

	        System.out.print("Taxa do dólar: ");
	        double taxa = sc.nextDouble();

	        double dolares = reais / taxa;

	        System.out.println("Valor em dólares: " + dolares);

	        sc.close();
		
	}

}
