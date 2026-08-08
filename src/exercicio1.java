import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Pergunta o tamanho do vetor
        System.out.print("Digite o tamanho do vetor: ");
        int n = scanner.nextInt();

        int[] numeros = new int[n];

        // Preenchendo o vetor
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Bubble Sort
        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }

        // Mostrando vetor ordenado
        System.out.println("\nVetor ordenado:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        // Limpando o ENTER que ficou no Scanner
        scanner.nextLine();

        // Recebendo o nome
        System.out.print("\n\nDigite seu nome: ");
        String nome = scanner.nextLine();

        // Transformando o nome em vetor de caracteres
        char[] caracteres = nome.toLowerCase().toCharArray();

        int quantidadeVogais = 0;

        // Percorrendo os caracteres
        for (int i = 0; i < caracteres.length; i++) {

            if (caracteres[i] == 'a' ||
                    caracteres[i] == 'e' ||
                    caracteres[i] == 'i' ||
                    caracteres[i] == 'o' ||
                    caracteres[i] == 'u') {

                quantidadeVogais++;
            }
        }

        System.out.println("Quantidade de vogais: " + quantidadeVogais);

        scanner.close();
    }
}