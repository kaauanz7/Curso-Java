package POO.MetodosEspeciais;

public class                                                                                                                                                                                                                                                                    Main {
    public static void main(String[] args) {
        Caneta c1 = new Caneta("Bic Cristal", 0.5f);

        c1.setModelo("Fabber-Castell");
        c1.setPonta(0.5f);

        c1.status();

        System.out.println("Esse é o modelo: " + c1.getModelo());
        System.out.println("Essa é a ponta: " + c1.getPonta());

    }
}
