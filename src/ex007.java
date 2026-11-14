import java.util.Scanner;

public class ex007 {
    static int soma (int a, int b) {
        int sm = a + b;
        return sm;
    }

    static void parOuimpar (int a) {
        int poui = a % 2;
        if (poui != 0) {
            System.out.println("Número impar");
        }else {
            System.out.println("Número par");
        }
    }

    static void MaiorouMenor (int a, int b) {
        if (a > b) {
            System.out.println("Maior número: " + a);
        } else if (a < b) {
            System.out.println("Maior número: " + b);
        } else {
            System.out.println("Números são iguais: " + a + "e " + b );
        }
    }

    static void Contador (int comeco, int fim) {
        if (comeco > fim) {
            for (; comeco >= fim; comeco--) {
                System.out.println(comeco);
            }
        } else {
            for (; comeco <= fim; comeco++) {
                System.out.println(comeco);
            }
        }
    }

    static int tabuada (int a) {
        int res = 0;
        for (int multiplicando = 1; multiplicando <= 10; multiplicando++) {
             res = a * multiplicando;
            System.out.println(res);
        }
        return res;
    }


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n1 = teclado.nextInt();

        System.out.println("Digite outro número e irei soma-los: ");
        int n2 = teclado.nextInt();

        int resultado = soma(n1, n2);
        System.out.println(resultado);



        System.out.println("Digite um número, vou verificar se é impar ou par: ");
        int n3 = teclado.nextInt();

        parOuimpar(n3);

        System.out.println("Digite um número: ");
        int nA = teclado.nextInt();

        System.out.println("Digite outro número e vou verificar qual é maior: ");
        int nB = teclado.nextInt();

        MaiorouMenor(nA, nB);

        System.out.println("Digite o inicio: ");
        int inicio = teclado.nextInt();

        System.out.println("Digite o fim: ");
        int fim = teclado.nextInt();

        Contador(inicio, fim);

        System.out.println("Digite um número para mostrar sua tabuada: ");
        int multiplicador = teclado.nextInt();

         tabuada(multiplicador);
    }
}
