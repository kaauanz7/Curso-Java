public class ex006 {
    public static void main(String[] args) {
        int vetor [] = {1, 2, 3, 4, 5};

        for (int valor : vetor) {
            System.out.println(valor);
        }

        int vetor1 [] = {1, 2, 3, 4, 5, 6};
        int soma = 0;

        for (int contador = 0; contador < vetor1.length; contador ++) {
            soma += vetor1[contador];
        }
        System.out.println(soma);

        int vetor2 [] = {1, 2, 3, 4, 5, 6};
        int soma1 = 0;
        double media = 0;

        for (int contador1 = 0; contador1 < vetor2.length; contador1 ++) {
            soma1 += vetor2[contador1];
            media = (double) soma1 / vetor1.length;
        }
        System.out.println(media);
        System.out.println(soma1);

        int vetor3 [] = {1, 2, 3, 4, 5, 6, 7, 8};
        int maior = vetor3[0];
        int menor = vetor3[0];

        for (int contador2 = 0; contador2 < vetor3.length; contador2 ++) {
            if (vetor3[contador2] > maior) {
                maior = vetor3[contador2];
            }
            if (vetor3[contador2] < menor) {
                menor = vetor3[contador2];
            }
        }

        System.out.println("Número maior: " + maior);
        System.out.println("Número menor: " + menor);

        int vetor4 [] = {1, 2, 3, 4, 5, 6, 7, 8};
        int par = 0;
        int impar = 0;

        for (int contador3 = 0; contador3 < vetor4.length; contador3 ++) {
            if (vetor4[contador3] % 2 == 0) {
                par += 1;
            } else {
                impar += 1;
            }
        }

        System.out.println("Número de pares: " + par);
        System.out.println("Número de impares: " + impar);
    }
}
