package Joao;

import java.util.Scanner;

public class JPCS33 {

    public static void main(String[] args) {
        
        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva - RA: 0024820"); 
        System.out.println("* Classe JPCS33 - Exercício 33: Menu com opção de sair");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código "); 

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            
            // Evita erro caso o usuário digite algo não numérico
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next(); // descarta entrada inválida
                continue;
            }

            opcao = scanner.nextInt();
            
            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao != 2) {
                System.out.println("Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 2);  // Repete enquanto a opção for diferente de 2
        
        System.out.println("Saindo do programa...");
        
        scanner.close();
    }
}