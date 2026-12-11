package POO.IndicadoresDeVisibilidade;

public class Lapis {
    public String modelo;
    public String cor;
    private float ponta;
    protected int tamanho;
    protected boolean apontado;

    public void status() {
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Um lápis " + this.cor);
        System.out.println("Está apontado? " + this.apontado);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Tamanho: " + this.tamanho);
    }

    protected void apontar() {
        this.apontado = true;
        System.out.println("O lápis foi apontado!");
    }

    protected void desapontar() {
        this.apontado = false;
        System.out.println("O lápis não está apontado!");
    }

    private void escrever() {
        if (this.apontado == false) {
            System.out.println("Erro! Não consigo escrever");
        } else {
            System.out.println("Estou escrevendo");
        }
    }
}
