package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Qual a velocidade do carro (Km/h)? ");
            double vel = sc.nextDouble();
            
            if (vel > 80) {
                double multa = (vel - 80) * 5.0;
                System.out.printf("Você foi MULTADO! O valor da multa é R$%.2f\n", multa);
            } else {
                System.out.println("Velocidade dentro do limite. Boa viagem!");
            }
        }
    }
}