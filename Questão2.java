package atividade_banzai;

import java.util.Scanner;

public class Questão2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        System.out.println("Soma: " + (a + b));

        sc.close();
    }
}