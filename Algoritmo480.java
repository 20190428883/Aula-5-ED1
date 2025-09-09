import java.util.Scanner;

public class Algoritmo480 {

    public static int reverso(int num) {
        int soma = 0, resto;
        while (num > 0) {
            resto = num % 10;
            soma = soma * 10 + resto;
            num /= 10;
        }
        return soma;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = entrada.nextInt();

        int x = reverso(n);
        System.out.println(n + " - " + x);

        if (n == x) {
            System.out.println("É um número capicua!");
        } else {
            System.out.println("Não é um número capicua!");
        }

        entrada.close();
    }
}
