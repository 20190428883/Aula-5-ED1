import java.util.Scanner;

public class Algoritmo497 {

    public static void ordena(int[] vet) {
        int aux;
        for (int i = 0; i < vet.length - 1; i++) {
            for (int j = i + 1; j < vet.length; j++) {
                if (vet[i] > vet[j]) {
                    aux = vet[i];
                    vet[i] = vet[j];
                    vet[j] = aux;
                }
            }
        }
    }

    public static int busca(int[] vet, int chave) {
        int ini = 0, fim = vet.length - 1, meio;
        while (ini <= fim) {
            meio = (ini + fim) / 2;
            if (vet[meio] == chave) {
                return meio; 
            } else if (chave < vet[meio]) {
                fim = meio - 1;
            } else {
                ini = meio + 1;
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        Scanner inserir = new Scanner(System.in);
        int[] num = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite número " + (i + 1) + ": ");
            num[i] = inserir.nextInt();
        }

        System.out.print("Digite número de busca: ");
        int chave = inserir.nextInt();

        ordena(num);

        System.out.println("\nVETOR");
        for (int L = 0; L < num.length; L++) {
            System.out.println((L + 1) + " - " + num[L]);
        }

        int pos = busca(num, chave);
        if (pos >= 0) {
            System.out.println("\nosicao no vetor " + (pos + 1));
        } else {
            System.out.println("\nnão encontrado!");
        }

        inserir.close();
    }
}
