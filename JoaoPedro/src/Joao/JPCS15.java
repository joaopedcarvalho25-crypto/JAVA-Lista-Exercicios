package Joao;

import java.util.Scanner;

public class JPCS15 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS15 - Exercício 15: Fatorial de um número");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nDigite um número para calcular o fatorial: ");
        int numero = scanner.nextInt();
        
        long fatorial = 1; 
        
        for (int i = numero; i >= 1; i--) {
            fatorial = fatorial * i;
        }
        
        System.out.println("O fatorial de " + numero + " é: " + fatorial);
        
        scanner.close();
    }
}