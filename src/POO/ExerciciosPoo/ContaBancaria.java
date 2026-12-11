package POO.ExerciciosPoo;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial inválido. Conta criada com saldo zero.");
        }
    }

    public String getTitular() {
        return this.titular;
    }

    public void setTitular(String titularAtual) {
        this.titular = titularAtual;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Não é possível depositar zero reais ou menos.");
        }

        return this.saldo;
    }

    public void consultarInformacoes() {
        System.out.println("Titular da conta: " + titular);
        System.out.println("Seu saldo: R$ " + saldo);
    }
}