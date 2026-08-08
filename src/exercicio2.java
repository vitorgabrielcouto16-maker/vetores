import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor: ");
        int n = scanner.nextInt();

        int[] numeros = new int[n];

        // Recebendo os valores
        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o valor da posição " + i + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Alterando os valores
        for (int i = 0; i < numeros.length; i++) {

            if (i % 2 == 0) {

                // Posição par → eleva ao quadrado
                numeros[i] = (int) Math.pow(numeros[i], 2);

            } else {

                // Posição ímpar → multiplica por 2
                numeros[i] = numeros[i] * 2;
            }
        }

        // Exibindo o novo vetor
        System.out.println("\nNovo vetor:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        scanner.close();
    }
}