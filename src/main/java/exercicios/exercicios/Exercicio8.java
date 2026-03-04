package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Distância da viagem em Km: ");
            double dist = sc.nextDouble();
            
            double preco = (dist <= 200) ? (dist * 0.50) : (dist * 0.45);
            System.out.printf("O preço da passagem será: R$%.2f\n", preco);
        }
    }
}