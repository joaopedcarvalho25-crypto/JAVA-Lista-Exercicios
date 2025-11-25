package Joao;

import java.util.Scanner;

public class JPCS32 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS32 - Exercício 32: Tabuada de um número");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nDigite um número para ver a tabuada: ");
        int numero = scanner.nextInt();
        
        System.out.println("--- Tabuada do " + numero + " (com do-while) ---");
        
        int i = 1;
        
        do {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
            i++;
        } while (i <= 10);
        
        scanner.close();
    }
}