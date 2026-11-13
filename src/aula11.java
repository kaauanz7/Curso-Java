public class aula11 {

    static int contador (int inicio, int fim) {
        int contador = 0;

        for (; inicio <= fim; contador++){
            System.out.println(contador);
            inicio ++;
        };

        return contador;
    }

    public static void main(String[] args) {
        int resultado = contador(1, 100);
        System.out.println(resultado);
    }
}
