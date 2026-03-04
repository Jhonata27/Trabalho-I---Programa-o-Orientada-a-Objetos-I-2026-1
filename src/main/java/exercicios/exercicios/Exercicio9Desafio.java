package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio9Desafio {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Segmento 1: ");
            double a = sc.nextDouble();
            System.out.print("Segmento 2: ");
            double b = sc.nextDouble();
            System.out.print("Segmento 3: ");
            double c = sc.nextDouble();
            
            if (a < b + c && b < a + c && c < a + b) {
                System.out.print("É possível formar um triângulo ");
                if (a == b && b == c) {
                    System.out.println("EQUILÁTERO.");
                } else if (a != b && b != c && a != c) {
                    System.out.println("ESCALENO.");
                } else {
                    System.out.println("ISÓSCELES.");
                }
            } else {
                System.out.println("NÃO é possível formar um triângulo com essas retas.");
            }
        }
    }
}