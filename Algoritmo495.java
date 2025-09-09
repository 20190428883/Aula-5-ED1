import java.util.Scanner;

public class Algoritmo495 {

    public static void ordena(String[] vet) {
        String aux;
        for (int i = 0; i < vet.length - 1; i++) {
            for (int j = i + 1; j < vet.length; j++) {
                if (vet[i].compareTo(vet[j]) > 0) {
                    aux = vet[i];
                    vet[i] = vet[j];
                    vet[j] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite nome: ");
            nomes[i] = entrada.nextLine();
        }

        ordena(nomes);

        System.out.println("\nNomes ordenados:\n");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + " - " + nomes[i]);
        }

        entrada.close();
    }
}
