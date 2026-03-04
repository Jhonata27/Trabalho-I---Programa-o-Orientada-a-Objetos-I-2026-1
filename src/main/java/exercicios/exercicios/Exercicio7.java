package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Sexo (M/F): ");
            char sexo = sc.next().toUpperCase().charAt(0);
            System.out.print("Valor das compras: R$");
            double valor = sc.nextDouble();
            
            double desconto = (sexo == 'F') ? 0.13 : 0.08;
            double valorFinal = valor - (valor * desconto);
            
            System.out.printf("Cliente: %s | Valor com desconto: R$%.2f\n", nome, valorFinal);
        }
    }
}