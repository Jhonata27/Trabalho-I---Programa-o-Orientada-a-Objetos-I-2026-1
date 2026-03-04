package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio22Desafio {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite o primeiro termo da PA: ");
            int a1 = sc.nextInt();
            System.out.print("Digite a razão da PA: ");
            int r = sc.nextInt();
            
            int soma = 0;
            System.out.print("Os 10 primeiros elementos são: ");
            
            for (int i = 0; i < 10; i++) {
                int termo = a1 + (i * r);
                System.out.print(termo + " ");
                soma += termo;
            }
            
            System.out.println("\nA soma entre todos os valores da sequência é: " + soma);
        }
    }
}