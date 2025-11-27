import java.util.Scanner;

public class trabalho {

    public static void preencherRecursivo(int[] arr, int index) {
        if (index >= arr.length) {
            return;
        }

        arr[index] = index + 1;

        preencherRecursivo(arr, index + 1);
    }

    public static void exibirRecursivo(int[] arr, int index) {
        if (index >= arr.length) {
            return;
        }

        System.out.println("Índice " + index + ": " + arr[index]);

        exibirRecursivo(arr, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        while (true) {
            System.out.print("digite o tamanho do array (número inteiro positivo): ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n > 0) {
                    break;
                } else {
                    System.out.println("o tamanho deve ser um número inteiro positivo");
                }
            } else {
                System.out.println("Entrada inválida, por favor, digite um número inteiro");
                scanner.next();
            }
        }

        int[] arrayDeInteiros = new int[n];
        System.out.println("array de tamanho " + n + " criado");

        System.out.println("\nPreenchendo o array recursivamente...");
        preencherRecursivo(arrayDeInteiros, 0);

        System.out.print("Array preenchido: [");
        for (int i = 0; i < arrayDeInteiros.length; i++) {
            System.out.print(arrayDeInteiros[i] + (i < arrayDeInteiros.length - 1 ? ", " : ""));
        }
        System.out.println("]");

        System.out.println("\nExibindo os elementos do array recursivamente:");
        exibirRecursivo(arrayDeInteiros, 0);

        scanner.close();
    }
}
