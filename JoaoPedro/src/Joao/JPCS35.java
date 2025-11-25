package Joao;

import java.util.Scanner;

public class JPCS35 {

    public static void main(String[] args) {

        System.out.println("************************************************");
        System.out.println("* Aluno: João Pedro Carvalho da Silva- RA: 0024820");
        System.out.println("* Classe JPCS35 - Exercício 35: Número positivo obrigatório");
        System.out.println("************************************************");
        System.out.println("abaixo o restante do código ");

        Scanner scanner = new Scanner(System.in);
        double numero;

        // Pede o número pelo menos uma vez e repete se o número não for positivo
        do {
            System.out.print("\nDigite um número POSITIVO: ");

            // Verifica se o próximo token é um número (evita InputMismatchException)
            if (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida. Por favor digite um número.");
                scanner.next(); // descarta token inválido
                numero = -1; // força repetição
                continue;
            }

            numero = scanner.nextDouble();

            if (numero <= 0) {
                System.out.println("Valor inválido. O número deve ser maior que zero.");
            }

        } while (numero <= 0);

        System.out.println("Número válido digitado: " + numero);

        scanner.close();
    }
}