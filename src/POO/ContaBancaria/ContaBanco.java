package POO.ContaBancaria;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ContaBanco {

    Scanner teclado = new Scanner(System.in);
    String CC;
    String CP;

    public int numConta;
    protected String tipoConta;
    private String donoConta;
    private int saldoConta;
    private boolean statusConta;
    private static int contador = 0;

    public void ContaBanco (boolean statusConta, float saldoConta){
        this.statusConta = false;
        this.saldoConta = 0;
    }

    public void abrirConta() {
        contador++;
        this.numConta = contador;

        this.statusConta = true;

        System.out.println("Nome do titular da conta: ");
        String donodaConta = teclado.nextLine();
        this.donoConta = donodaConta;

        System.out.println("Você deseja abrir uma conta corrente ou conta poupança?");
        System.out.println("CC para Conta corrente e CP para Conta poupança:");

        String tipodeConta = teclado.next();
        if (tipodeConta.equals("CC")) {
            this.tipoConta = CC;
            this.saldoConta = 50;
        } if (tipodeConta.equals("CP")) {
            this.tipoConta = CP;
            this.saldoConta = 150;
        }
    }
}
