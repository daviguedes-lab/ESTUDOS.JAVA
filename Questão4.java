package atividade_banzai;

import java.util.Scanner;

public class Questão4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		  System.out.print("Temperatura em Celsius: "); 
		  double c = sc.nextDouble();
		
		  double f = (c * 9/5) + 32;
		  
		  System.out.println("Fahrenheit: " + f);
		  
		   sc.close();
	}

}
