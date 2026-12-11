package POO.ExerciciosPoo;

public class Pessoa {
    public String nome;
    public int idade;
    public float altura;

    public Pessoa (String nome, int idade, float altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }

    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
    }
}
