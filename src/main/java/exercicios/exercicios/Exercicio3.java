package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome do aluno: ");
            String nome = sc.nextLine();
            System.out.print("Nota 1: ");
            double n1 = sc.nextDouble();
            System.out.print("Nota 2: ");
            double n2 = sc.nextDouble();
            
            double media = (n1 + n2) / 2;
            System.out.printf("A média de %s é %.1f\n", nome, media);
            
            if (media >= 7.0) {
                System.out.println("Bom aproveitamento!");
            } else {
                System.out.println("Não teve um bom aproveitamento.");
            }
        }
    }
}