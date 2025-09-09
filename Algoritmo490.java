import java.util.Scanner;

public class  Algoritmo490{

    public static int restantes(char[] vet, char x) {
        int cont = 0;
        for (int i = 0; i < vet.length; i++) {
            if (vet[i] == x) {
                vet[i] = '*';
                cont++;
            }
        }
        return cont;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nome = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite palavra em minuscula " + (i + 1) + ": ");
            nome[i] = entrada.nextLine();
            char[] vetor = nome[i].toCharArray();
            restantes(vetor, 'c');
            nome[i] = new String(vetor);
        }

        System.out.println("\nPalavras alteradas:");
        for (int L = 0; L < 10; L++) {
            System.out.println((L + 1) + " - " + nome[L]);
        }

        entrada.close();
    }
}
