package POO.MetodosEspeciais;

public class Caneta {

    public String modelo;
    private float ponta;
    private boolean tampada;

    public Caneta(String modelo, float ponta) {
        this.modelo = modelo;
        this.ponta = ponta;
        this.tampada = true;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getPonta() {
        return this.ponta;
    }

    public void setPonta(float ponta) {
         this.ponta = ponta;
    }

    void status() {
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Está tampada? " + this.tampada);
    }
}