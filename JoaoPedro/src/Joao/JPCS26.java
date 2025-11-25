package Joao;

import java.util.Scanner;

public class JPCS26 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS26 - Exercício 26: Número primo com while");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nDigite um número para verificar se é primo: ");
        int numero = scanner.nextInt();
        
        int contadorDeDivisores = 0;
        int i = 1; 
        
        while (i <= numero) { 
            if (numero % i == 0) {
                contadorDeDivisores++;
            }
            i++; 
        }
        
        if (contadorDeDivisores == 2) {
            System.out.println("O número " + numero + " é PRIMO.");
        } else {
            System.out.println("O número " + numero + " NÃO é primo.");
        }
        
        scanner.close();
    }
}