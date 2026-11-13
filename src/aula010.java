public class aula010 {

    static int soma1 (int c, int d) {
        int sm = c + d;
        return sm;
    }

    static void soma (int a, int b) {
        int s = a + b;
        System.out.println("A soma é " + s);
    }

    public static void main(String[] args) {
        soma(18, 19);
        int soma2 = soma1(10, 1);
        System.out.println("A soma é " + soma2);
        }
    }

