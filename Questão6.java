package atividade_banzai;

import java.util.Scanner;

public class Questão6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner (System.in);
		
        System.out.print("Salário: ");
        double salario = sc.nextDouble();
        
        double novoSalario = salario * 1.10;

        System.out.println("Novo salário: " + novoSalario);

        sc.close();
        
	}

}
