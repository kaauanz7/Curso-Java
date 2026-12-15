package POO.ContaBancaria;

public class Main {
    public static void main(String[] args) {

        // Teste de abertura e fechamento
        ContaBanco conta1 = new ContaBanco();
        conta1.abrirConta();
        conta1.status();
        conta1.sacar(conta1.getSaldoConta());
        conta1.fecharConta();
        conta1.status();

        // Teste de depósito e saque
        ContaBanco conta2 = new ContaBanco();
        conta2.abrirConta();
        conta2.depositar(200);
        conta2.sacar(50);
        conta2.status();

        // Teste de mensalidade
        ContaBanco conta3 = new ContaBanco();
        conta3.abrirConta();
        conta3.pagarMensalidade();
        conta3.status();

        // Teste de getters e setters
        ContaBanco conta4 = new ContaBanco();

        conta4.setNumConta(100);
        conta4.setTipoConta("CC");
        conta4.setDonoConta("Kauan");
        conta4.setSaldoConta(500);
        conta4.setStatusConta(true);

        conta4.status();
    }
}