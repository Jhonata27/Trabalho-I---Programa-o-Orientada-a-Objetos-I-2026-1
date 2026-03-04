package exercicios.exercicios;

public class Exercicio19 {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 6; i <= 100; i += 2) {
            soma += i;
        }
        System.out.println("O resultado da soma (6+8+...+100) é: " + soma);
    }
}