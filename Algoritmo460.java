import java.util.Scanner;  // Biblioteca para entrada de dados via promct!

public class Algoritmo460 {
    public static int dobro(int x) {
    return x * 2;
    }

    public static void main(String[] args) {
        Scanner inserir = new Scanner(System.in);
        int a;

        for (int c = 1; c <= 3; c++) {
            System.out.print("Digite um número: ");
            a = inserir.nextInt();
            System.out.println("Dobro: " + dobro(a));
            System.out.println();
        }

        inserir.close();
    }
}
