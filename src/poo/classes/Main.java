package poo.classes;

public class Main {
    public static void main(String[] args) {

        Caneta c1 = new Caneta();

        c1.modelo = "Bic";
        c1.cor = "azul";
        c1.ponta = 0.5f;
        c1.carga = 80;
        c1.status();
        c1.tampar();
        c1.rabiscar();

        Caneta c2 = new Caneta();

        c2.modelo = "Faber-Castell";
        c2.cor = "Vermelho";
        c2.ponta = 1.0f;
        c2.carga = 100;
        c2.status();
        c2.destampar();
        c2.rabiscar();
    }
}
