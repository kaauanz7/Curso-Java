package POO.ExerciciosPoo;

public class ExClassesVisibilidadesMetodos {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Kauan", 18, 1.80f);
        Pessoa p2 = new Pessoa("Julia", 19, 1.60f);

        p1.apresentar();
        p2.apresentar();

        ControleRemoto c1 = new ControleRemoto("Samsung", 89);

        c1.status();

        c1.aumentarVolume(10);
        c1.status();

        c1.diminuirVolume(5);
        c1.status();

        ContaBancaria cb1 = new ContaBancaria("Kauan", 200);

        cb1.consultarInformacoes();

        cb1.depositar(200);
        cb1.consultarInformacoes();

        cb1.depositar(0);
        cb1.consultarInformacoes();

        System.out.println("Saldo pelo getter: R$ " + cb1.getSaldo());
    }
}