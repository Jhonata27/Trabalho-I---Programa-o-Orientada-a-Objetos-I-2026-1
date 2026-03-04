package exercicios.exercicios;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Largura (m): ");
            double largura = sc.nextDouble();
            System.out.print("Comprimento (m): ");
            double comprimento = sc.nextDouble();
            
            double area = largura * comprimento;
            System.out.printf("Área do terreno: %.2fm² - ", area);
            
            if (area < 100) {
                System.out.println("TERRENO POPULAR");
            } else if (area <= 500) {
                System.out.println("TERRENO MASTER");
            } else {
                System.out.println("TERRENO VIP");
            }
        }
    }
}