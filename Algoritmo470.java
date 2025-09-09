import java.util.Scanner;

public class Algoritmo470 {

    public static boolean prim(int n) { // Função para analisar se o número é primo ou não!
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false; 
            }
        }
        return true; 
    }

    public static void main(String[] args) {
        Scanner inserir = new Scanner(System.in);
        System.out.print("Digite um número > 0: ");
        int num = inserir.nextInt();

        if (prim(num)) {
            System.out.println(num + " é primo!");
        } else {
            System.out.println(num + " não é primo!");
        }

        inserir.close();
    }
}
