import java.util.Arrays;
import java.util.Scanner;

public class ex006pt2 {
    public static void main(String[] args) {
        int vetor [] = {23, 323, 35,34, 234, 234,54, 123};

        Scanner teclado = new Scanner(System.in);

        System.out.println("Me diga um número: ");
        int numero = teclado.nextInt();

        Arrays.sort(vetor);
        int posicao = Arrays.binarySearch(vetor, numero);

        if (posicao < 0) {
            System.out.println("Não encontrado");
        } else {
            System.out.println("Número encontrado");
        }


        int vetor1 [] = {12, 34, 54, 233, 32, 31};

        Arrays.sort(vetor1);

        for (int c = 0; c < vetor1.length; c++) {
            System.out.println(vetor1[c]);
        }

        for (int c= vetor1.length - 1; c >= 0; c--) {
            System.out.println(vetor1[c]);
        }


        int vetor2 [] = {12, 34, 54, 233, 32, 31};

        for (int c = 0; c < vetor2.length; c++) {
            System.out.println(vetor2[c]);
        }

        for (int c= vetor2.length - 1; c >= 0; c--) {
            System.out.println(vetor2[c]);
        }


        String nome [] = {"Kauan", "João", "Lucas", "Gabriel", "Pedro"};
        int notas [] = {10, 5, 6, 4, 1,};

        for(int i = 0; i < nome.length; i ++) {
            System.out.println("Seu nome é " + nome[i] + " e sua nota é " + notas[i]);
        }
    }
}
