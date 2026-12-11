package POO.ExerciciosPoo;

public class ControleRemoto {
    String marca;
    int volume;
    int carga;
    boolean ligado;

    public ControleRemoto(String marca, int carga) {
        this.marca = marca;
        this.volume = 0;
        this.carga = carga;
        this.ligado = false;
    }

    public void ligar() {
        if (ligado == false) {
            ligado = true;
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
        }
    }

    public int aumentarVolume(int volumeAumentado) {
        if (volumeAumentado > 0) {
            volume += volumeAumentado;
        } else {
            System.out.println("ERRO! Informe um valor positivo.");
        }

        return this.volume;
    }

    public int diminuirVolume(int volumeDiminuido) {
        if (volumeDiminuido > 0 && volumeDiminuido <= volume) {
            volume -= volumeDiminuido;
        } else {
            System.out.println("ERRO! Volume inválido.");
        }

        return this.volume;
    }

    public void status() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Carga: " + carga);
        System.out.println("Ligado: " + ligado);
    }
}