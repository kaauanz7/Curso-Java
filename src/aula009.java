import java.util.Arrays;

public class aula009 {
    public static void main(String[] args) {
        int vetor [] = new int[4];
        vetor [0] = 1;
        vetor [1] = 2;
        vetor [2] = 3;
        vetor [3] = 4;

        for (int contador1 = 0; contador1 <= 3; contador1 += 1){
            System.out.println(vetor[contador1]);
        }

        int vetor2 [] = {4, 5, 6, 7, 8, 9};

        System.out.println("Total de casas do vetor é " + vetor2.length);

        for (int contador2 = 0; contador2 <= vetor2.length - 1; contador2 +=1) {
            System.out.println(vetor2[contador2]);
        }


        String mes [] = {"Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez"};
        int dias [] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        for (int i = 0; i < mes.length; i ++) {
            System.out.println("O mês de " + mes[i] + " tem o total de " + dias[i] + " dias");
        }

        int vetor3 [] = {12, 43, 532, 32, 23};

        Arrays.sort(vetor3);
        int posicao = Arrays.binarySearch(vetor3, 532);

        for (int valor : vetor3){
            System.out.println(valor);
        }

        System.out.println("Este valor está na posição "+ posicao);

        int vetor4 [] = new int[20];
        Arrays.fill(vetor4,0);
        for (int valor2 : vetor4){
            System.out.println(valor2);
        }
    }
}
