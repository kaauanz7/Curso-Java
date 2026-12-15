package POO.ContaBancaria;

public class ContaBanco {

    public int numConta;
    protected String tipoConta;
    private String donoConta;
    private int saldoConta;
    private boolean statusConta;


    public void ContaBanco (boolean statusConta, float saldoConta){
        this.statusConta = false;
        this.saldoConta = 0;
    }
}
