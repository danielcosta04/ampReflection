// DANIEL PEREIRA DA COSTA - RA: 1013783
package model;

public class Turma {
    //
    // ATRIBUTOS
    //
    private String codigo;
    private String disciplina;
    private int vagas;
    private double valorMensalidade;

    //
    // MÉTODOS
    //
    static {
        System.out.println("Classe Turma Carregada!");
    }

    public Turma() {
        super();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = vagas;
    }

    public double getValorMensalidade() {
        return valorMensalidade;
    }

    public void setValorMensalidade(double valorMensalidade) {
        this.valorMensalidade = valorMensalidade;
    }

    @Override
    public String toString() {
        return "Turma [codigo=" + codigo + ", disciplina=" + disciplina + 
               ", vagas=" + vagas + ", valorMensalidade=" + valorMensalidade + "]";
    }
}
