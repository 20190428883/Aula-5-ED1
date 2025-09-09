import java.util.Scanner;

public class Algoritmo500 {

    public static void entrada(int[] vet, String nome) {
        Scanner inserir = new Scanner(System.in);
        System.out.println("\nEntrada do VETOR " + nome + ":");
        for (int i = 0; i < vet.length; i++) {
            System.out.print("Digite número " + (i + 1) + ": ");
            vet[i] = inserir.nextInt();
        }
    }

    public static void imprime(int[] vet, String nome) {
        System.out.println("\nVETOR " + nome + ":");
        for (int i = 0; i < vet.length; i++) {
            System.out.println((i + 1) + " - " + vet[i]);
        }
    }

    public static void soma(int[] a, int[] b) {
        System.out.println("\nSOMA DOS VETORES:");
        for (int i = 0; i < a.length; i++) {
            System.out.println((a[i] + b[i]));
        }
    }

    public static void subtrai(int[] a, int[] b) {
        System.out.println("\nDIFERENÇA DOS VETORES:");
        for (int i = 0; i < a.length; i++) {
            System.out.println((a[i] - b[i]));
        }
    }

    public static void main(String[] args) {
        Scanner adicionar = new Scanner(System.in);
        int[] vetA = new int[5];
        int[] vetB = new int[5];
        boolean flagA = false, flagB = false;
        int op;

        do {
            System.out.println("\n VETORES\n");
            System.out.println("1. Dados do VETOR A");
            System.out.println("2. Dados do VETOR B");
            System.out.println("3. Imprime VETORES");
            System.out.println("4. Soma VETORES");
            System.out.println("5. Subtrai VETORES");
            System.out.println("6. Sai do programa");
            System.out.print("OPCAO: ");
            op = adicionar.nextInt();

            switch (op) {
                case 1:
                    entrada(vetA, "A");
                    flagA = true;
                    break;
                case 2:
                    entrada(vetB, "B");
                    flagB = true;
                    break;
                case 3:
                    if (flagA && flagB) {
                        imprime(vetA, "A");
                        imprime(vetB, "B");
                    } else {
                        System.out.println("Escolha primeiro os vetores A e B!");
                    }
                    break;
                case 4:
                    if (flagA && flagB) {
                        soma(vetA, vetB);
                    } else {
                        System.out.println("Escolha primeiro os vetores A e B!");
                    }
                    break;
                case 5:
                    if (flagA && flagB) {
                        subtrai(vetA, vetB);
                    } else {
                        System.out.println("Preencha primeiro os vetores A e B!");
                    }
                    break;
                case 6:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (op != 6);

        adicionar.close();
    }
}
