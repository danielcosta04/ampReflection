// DANIEL PEREIRA DA COSTA - RA: 1013783

package model;

public class Aluno {
    //
    // ATRIBUTOS
    //
    private String cpf;
    private String nome;
    private int idade;
    private double media;

    //
    // MÉTODOS
    //
    static {
        System.out.println("Classe Aluno Carregada!");
    }

    public Aluno() {
        super();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    @Override
    public String toString() {
        return "Aluno [cpf=" + cpf + ", nome=" + nome + ", idade=" + idade + ", media=" + media + "]";
    }
}