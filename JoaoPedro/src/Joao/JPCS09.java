package Joao;

import java.util.Scanner;
import java.util.Arrays; 

public class JPCS09 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS09 - Exercício 9: Ordem crescente (três números)");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        
        int[] numeros = new int[3];
        
        System.out.print("Digite o primeiro número: ");
        numeros[0] = scanner.nextInt();
        
        System.out.print("Digite o segundo número: ");
        numeros[1] = scanner.nextInt();
        
        System.out.print("Digite o terceiro número: ");
        numeros[2] = scanner.nextInt();
        
        Arrays.sort(numeros);
        
        System.out.println("Os números em ordem crescente são: ");
        System.out.println(numeros[0]);
        System.out.println(numeros[1]);
        System.out.println(numeros[2]);
        
        scanner.close(); 
    }
}