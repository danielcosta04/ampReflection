// DANIEL PEREIRA DA COSTA - RA: 1013783
package model;

public class Professor {
    //
    // ATRIBUTOS
    //
    private String cpf;
    private String nome;
    private int cargaHorariaSemanal;
    private double salarioHora;

    //
    // MÉTODOS
    //
    static {
        System.out.println("Classe Professor Carregada!");
    }

    public Professor() {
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

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    public double getSalarioHora() {
        return salarioHora;
    }

    public void setSalarioHora(double salarioHora) {
        this.salarioHora = salarioHora;
    }

    @Override
    public String toString() {
        return "Professor [cpf=" + cpf + ", nome=" + nome + 
               ", cargaHorariaSemanal=" + cargaHorariaSemanal + 
               ", salarioHora=" + salarioHora + "]";
    }
}