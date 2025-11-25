package Joao;

import java.util.Scanner;

public class JPCS34 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820"); 
        System.out.println("* Classe JPCS34 - Exercício 34: Pedir senha até acertar");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        int senhaCorreta = 1111;
        int tentativa = -1;
        
        do {
            System.out.print("\nDigite a senha (números): ");
            
            // Evita erro caso o usuário digite algo que não seja número
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next(); // descarta entrada inválida
                continue;
            }

            tentativa = scanner.nextInt();
            
            if (tentativa != senhaCorreta) {
                System.out.println("Senha incorreta.");
            }
            
        } while (tentativa != senhaCorreta); // Continua pedindo até acertar
        
        System.out.println("Acesso liberado!");
        
        scanner.close();
    }
}