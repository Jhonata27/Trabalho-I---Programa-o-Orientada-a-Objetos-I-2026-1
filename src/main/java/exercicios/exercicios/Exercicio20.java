package exercicios.exercicios;

public class Exercicio20 {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 500; i >= 0; i -= 50) {
            soma += i;
        }
        System.out.println("O resultado da soma (500+450+...+0) é: " + soma);
    }
}