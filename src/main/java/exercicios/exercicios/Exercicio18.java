package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite o primeiro Valor: ");
            int inicio = sc.nextInt();
            System.out.print("Digite o último Valor: ");
            int fim = sc.nextInt();
            System.out.print("Digite o incremento: ");
            int inc = Math.abs(sc.nextInt()); // Garante incremento sempre positivo para o cálculo
            
            System.out.print("Contagem: ");
            if (inicio < fim) {
                for (int i = inicio; i <= fim; i += inc) {
                    System.out.print(i + " ");
                }
            } else {
                for (int i = inicio; i >= fim; i -= inc) {
                    System.out.print(i + " ");
                }
            }
            System.out.println("Acabou!");
        }
    }
}