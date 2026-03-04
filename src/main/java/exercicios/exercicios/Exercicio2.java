package exercicios.exercicios;

import java.util.Scanner;
import java.time.Year;

public class Exercicio2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ano de nascimento: ");
            int ano = sc.nextInt();
            int idade = Year.now().getValue() - ano;
            
            System.out.println("Você tem " + idade + " anos.");
            if (idade >= 16) {
                System.out.println("Você JÁ PODE votar.");
            } else {
                System.out.println("Você NÃO PODE votar.");
            }
        }
    }
}