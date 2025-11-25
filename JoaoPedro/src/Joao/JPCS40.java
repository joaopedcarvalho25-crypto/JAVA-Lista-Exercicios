package Joao;

import java.util.Scanner;

public class JPCS40 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS40 - Exercício 40: Ler números e mostrar o maior");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        int numero = -1; // inicializa para evitar erro de "might not be initialized"
        
        // Começa o 'maior' com o menor valor possível
        int maiorNumero = Integer.MIN_VALUE; 
        
        System.out.println("\nDigite números positivos. Digite um negativo para parar.");
        
        do {
            System.out.print("Digite um número: ");

            // Evita erro quando o usuário digita algo que não é número
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next(); // descarta entrada inválida
                continue;      // volta pro início do laço sem mudar 'numero'
            }

            numero = scanner.nextInt();
            
            // Só compara se o número for positivo
            if (numero >= 0 && numero > maiorNumero) {
                maiorNumero = numero;
            }
            
        } while (numero >= 0); // Repete enquanto o número for positivo (ou zero)
        
        // Verifica se algum número positivo foi digitado
        if (maiorNumero == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número positivo digitado foi: " + maiorNumero);
        }
        
        scanner.close();
    }
}