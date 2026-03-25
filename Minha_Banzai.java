package atividade_banzai;

import java.util.Scanner;

public class Minha_Banzai {
   public static void main(String[] args) {
	   
	   Scanner leitor = new Scanner(System.in);
	   
	   System.out.print("Digite um número inteiro: ");
	   
       // Lê o número digitado
       int numero = leitor.nextInt();

       // Cálculos
       int antecessor = numero - 1;
       int sucessor = numero + 1;
       
       // Exibe o resultado
       System.out.println("Antecessor: " + antecessor);
       System.out.println("Sucessor: " + sucessor);

       leitor.close();
   }
}
   