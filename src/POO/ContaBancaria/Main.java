package POO.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBanco conta1 = new ContaBanco();

        conta1.abrirConta();
        conta1.status();
        conta1.fecharConta();
        conta1.status();
    }
}