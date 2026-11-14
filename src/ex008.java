import java.util.Scanner;

public class ex008 {

    static int[][] matriz(int linha, int coluna) {
        int[][] matriz = new int[linha][coluna];
        return matriz;
    }

    static void preencher(int[][] matriz, Scanner teclado) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Preenchendo linha " + (i + 1) + " e coluna " + (j + 1));
                matriz[i][j] = teclado.nextInt();
            }
        }
    }

    static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int somaMatriz(int[][] matriz) {
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                soma += matriz[i][j];
            }
        }
        return soma;
    }

    static int[] maiorOuMenor(int[][] matriz) {
        int maior = matriz[0][0];
        int menor = matriz[0][0];
        int linhaMaior = 0;
        int colunaMaior = 0;
        int linhaMenor = 0;
        int colunaMenor = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    linhaMaior = i + 1;
                    colunaMaior = j + 1;
                }
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    linhaMenor = i + 1;
                    colunaMenor = j + 1;
                }
            }
        }

        return new int[]{maior, menor, linhaMaior, colunaMaior, linhaMenor, colunaMenor};
    }

    static int diagonalPrincipal(int[][] matriz) {
        int somaDiagonal = 0;
        for (int i = 0; i < matriz.length; i++) {
            somaDiagonal += matriz[i][i];
        }
        return somaDiagonal;
    }

    static int diagonalSecundaria(int[][] matriz) {
        int somaDiagonalSec = 0;
        int j = 0;

        for (int i = matriz.length - 1; i >= 0; i--) {
            somaDiagonalSec += matriz[i][j];
            j++;
        }

        return somaDiagonalSec;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] matriz1 = matriz(3, 3);

        preencher(matriz1, teclado);
        mostrarMatriz(matriz1);

        int soma = somaMatriz(matriz1);
        System.out.println(soma);

        int[][] matriz2 = matriz(3, 4);

        preencher(matriz2, teclado);

        int[] resultado = maiorOuMenor(matriz2);

        mostrarMatriz(matriz2);

        System.out.println("Maior número: " + resultado[0]);
        System.out.println("Menor número: " + resultado[1]);
        System.out.println("Linha do maior número: " + resultado[2]);
        System.out.println("Coluna do maior número: " + resultado[3]);
        System.out.println("Linha do menor número: " + resultado[4]);
        System.out.println("Coluna do menor número: " + resultado[5]);

        int[][] matriz3 = matriz(4, 4);

        preencher(matriz3, teclado);
        mostrarMatriz(matriz3);

        int diagonal1 = diagonalPrincipal(matriz3);
        int diagonal2 = diagonalSecundaria(matriz3);

        System.out.println(diagonal1);
        System.out.println(diagonal2);
    }
}