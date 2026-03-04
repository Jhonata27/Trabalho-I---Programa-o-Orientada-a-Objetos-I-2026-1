package exercicios.exercicios;

import java.util.Scanner;
import java.time.Year;

public class Exercicio6 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ano de nascimento do rapaz: ");
            int ano = sc.nextInt();
            int idade = Year.now().getValue() - ano;
            
            if (idade < 18) {
                System.out.println("Faltam " + (18 - idade) + " ano(s) para o alistamento.");
            } else if (idade > 18) {
                System.out.println("Já se passaram " + (idade - 18) + " ano(s) do alistamento.");
            } else {
                System.out.println("Você deve se alistar ESTE ANO!");
            }
        }
    }
}