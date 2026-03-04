package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nome do funcionário: ");
            String nome = sc.nextLine();
            System.out.print("Salário atual: R$");
            double salario = sc.nextDouble();
            System.out.print("Anos na empresa: ");
            int anos = sc.nextInt();
            
            double aumento;
            if (anos <= 3) {
                aumento = 0.03;
            } else if (anos < 10) {
                aumento = 0.125;
            } else {
                aumento = 0.20;
            }
            
            double novoSalario = salario + (salario * aumento);
            System.out.printf("O novo salário de %s será R$%.2f\n", nome, novoSalario);
        }
    }
}