package POO.ContaBancaria;

import java.util.Scanner;

public class ContaBanco {

    Scanner teclado = new Scanner(System.in);

    public int numConta;
    protected String tipoConta;
    private String donoConta;
    private double saldoConta;
    private boolean statusConta;
    private static int contador = 0;

    public ContaBanco() {
        this.statusConta = false;
        this.saldoConta = 0;
    }

    public void status() {
        System.out.println("===== STATUS DA CONTA =====");
        System.out.println("Número: " + numConta);
        System.out.println("Titular: " + donoConta);
        System.out.println("Tipo: " + tipoConta);
        System.out.println("Saldo: R$ " + saldoConta);
        System.out.println("Conta ativa: " + statusConta);
        System.out.println("===========================");
    }

    public void abrirConta() {

        System.out.println("Nome do titular da conta: ");
        String donodaConta = teclado.nextLine();
        this.donoConta = donodaConta;

        System.out.println("Você deseja abrir uma conta corrente ou conta poupança?");
        System.out.println("CC para Conta corrente e CP para Conta poupança:");

        String tipodeConta = teclado.next();
        if (tipodeConta.equals("CC")) {
            this.tipoConta = "CC";
            this.saldoConta = 50;

            contador++;
            this.numConta = contador;

            this.statusConta = true;

        } else if (tipodeConta.equals("CP")) {
            this.tipoConta = "CP";
            this.saldoConta = 150;

            contador++;
            this.numConta = contador;

            this.statusConta = true;

        } else {
            System.out.println("ERRO! Tente Novamente!");
        }
    }

    public void fecharConta() {
        if (saldoConta != 0) {
            System.out.println("ERRO! Seu saldo deve ser 0,00 Reais!");
        } else if (statusConta == false) {
            System.out.println("Sua conta já está fechada!!");
        } else {
            statusConta = false;
        }
    }

    public double depositar(double deposito) {
        if (deposito == 0 || deposito < 0) {
            System.out.println("ERRO! Esse valor não pode ser depositado!");
        }else if (statusConta == false) {
            System.out.println("Sua conta está fechada!!");
        }
        else {
            saldoConta += deposito;
        }
        return this.saldoConta;
    }

    public double sacar (double saque) {
        if (statusConta == false) {
            System.out.println("Sua conta está fechada!!");
        }else if (saque <= 0 || saque > saldoConta) {
            System.out.println("ERRO AO SACAR !!");
        }
        else {
            saldoConta -= saque;
        }
        return this.saldoConta;
    }

    public void pagarMensalidade() {
        if (statusConta == false) {
            System.out.println("Sua conta está fechada!!");
        } else if (saldoConta < 12) {
            System.out.println("Você precisa de no minímo 12 reais na conta!");
        }
        else {
            saldoConta -= 12;
        }
    }

    public int getNumConta() {
        return this.numConta;
    }

    public void setNumConta(int numeroConta) {
        this.numConta = numeroConta;
    }

    public String getTipoConta() {
        return this.tipoConta;
    }

    public void setTipoConta(String tipodaConta) {
        this.tipoConta = tipodaConta;
    }

    public String getDonoConta() {
        return this.donoConta;
    }

    public void setDonoConta(String donodaConta) {
        this.donoConta = donodaConta;
    }

    public double getSaldoConta() {
        return this.saldoConta;
    }

    public void setSaldoConta(double saldodaConta) {
        this.saldoConta = saldodaConta;
    }

    public boolean getStatusConta() {
        return this.statusConta;
    }

    public void setStatusConta(boolean statusdaConta) {
        this.statusConta = statusdaConta;
    }
}

