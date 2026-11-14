import java.util.Scanner;

public class ex007pt2 {
    static int fatorial(int a) {
        int fatorial = 1;

        for (int i = 1; i <= a; i++) {
            fatorial *= i;
        }
        return fatorial;
    }

    static boolean nPrimo(int a) {
        boolean nPrimo = true;
        if (a <= 1) {
            nPrimo = false;
        } else {
            for (int i = 2; i < a; i++) {
                if (a % i == 0) {
                    nPrimo = false;
                    break;
                }
            }
        }
        return nPrimo;
    }

    static double media(double a, double b, double c) {
        double mediaF = (a + b + c) / 3;

        if (mediaF >= 7) {
            System.out.println("Aprovado!");
        } else if (mediaF >= 5) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }
        return mediaF;
    }

    static void vetor(int a, int b, int c, int d) {
        int vetor[] = {a, b, c, d};

        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio < fim) {

            int vetorfim = vetor[inicio];

            vetor[inicio] = vetor[fim];

            vetor[fim] = vetorfim;

            inicio++;
            fim--;
        }

        for (int valor : vetor) {
            System.out.println(valor);
        }

    }

    static int invertido(int numero) {
        int invertido = 0;

        while (numero > 0) {
            int ultimo = numero % 10;
            invertido = invertido * 10 + ultimo;
            numero /= 10;
        }

        return invertido;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número irei mostrar seu fatorial: ");
        int n1 = teclado.nextInt();

        int fatorial = fatorial(n1);

        System.out.println("O resultado é " + fatorial);

        System.out.println("Digite um número: ");
        int num = teclado.nextInt();

        System.out.println(nPrimo(num));

        System.out.println("Digite sua primeira nota:");
        int nota1 = teclado.nextInt();

        System.out.println("Digite sua segunda nota:");
        int nota2 = teclado.nextInt();

        System.out.println("Digite sua terceira nota:");
        int nota3 = teclado.nextInt();

        media(nota1, nota2, nota3);

        System.out.println("Digite seu primeiro número:");
        int num1 = teclado.nextInt();

        System.out.println("Digite seu segundo número:");
        int num2 = teclado.nextInt();

        System.out.println("Digite seu terceiro número:");
        int num3 = teclado.nextInt();

        System.out.println("Digite seu quarto número:");
        int num4 = teclado.nextInt();

        vetor(num1, num2, num3, num4);

        System.out.println(invertido(1234));
    }
}
