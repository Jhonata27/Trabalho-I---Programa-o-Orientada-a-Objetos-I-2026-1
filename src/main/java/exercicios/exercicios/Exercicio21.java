package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int soma = 0;
            
            for (int i = 1; i <= 7; i++) {
                System.out.print("Digite o " + i + "º número inteiro: ");
                soma += sc.nextInt();
            }
            
            System.out.println("O somatório de todos os valores digitados é: " + soma);
        }
    }
}