package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite um número inteiro: ");
            int num = sc.nextInt();
            
            if (num % 2 == 0) {
                System.out.println("O número " + num + " é PAR.");
            } else {
                System.out.println("O número " + num + " é ÍMPAR.");
            }
        }
    }
}