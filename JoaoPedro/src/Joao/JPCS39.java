package Joao;

import java.util.Scanner;

public class JPCS39 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS39 - Exercício 39: Validar número entre 1 e 5");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        
        do {
            System.out.print("\nDigite um número entre 1 e 5: ");

            // Evita erro caso o usuário digite texto ou símbolo
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next(); // descarta a entrada inválida
                continue;
            }
            
            numero = scanner.nextInt();
            
            if (numero < 1 || numero > 5) {
                System.out.println("Valor inválido. Tente novamente.");
            }
            
        } while (numero < 1 || numero > 5); // Repete se estiver fora do intervalo
        
        System.out.println("Você digitou: " + numero);
        
        scanner.close();
    }
}