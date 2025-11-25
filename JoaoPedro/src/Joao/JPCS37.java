package Joao;

import java.util.Scanner;

public class JPCS37 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS37 - Exercício 37: Soma até o número ser múltiplo de 10");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero = 0;
        
        System.out.println("\nDigite números. O programa para quando um múltiplo de 10 for digitado.");
        
        do {
            System.out.print("Digite um número: ");

            // Evita erro caso o usuário digite algo que não seja número
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next(); // descarta valor inválido
                continue;
            }
            
            numero = scanner.nextInt();
            
            if (numero % 10 != 0) { 
                soma = soma + numero; 
            }
            
        } while (numero % 10 != 0); // Repete ENQUANTO não for múltiplo de 10
        
        System.out.println("Múltiplo de 10 digitado. A soma dos anteriores é: " + soma);
        
        scanner.close();
    }
}