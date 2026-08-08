import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome :");
        String nome = sc.nextLine();

        char[] caracteres = nome.toCharArray();

        System.out.print("\nNome invertido: ");

        for (int i = caracteres.length - 1; i >= 0; i--) {
            System.out.print(caracteres[i]);
        }

        sc.close();
    }
}


