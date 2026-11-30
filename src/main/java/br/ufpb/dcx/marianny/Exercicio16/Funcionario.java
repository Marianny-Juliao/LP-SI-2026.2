package br.ufpb.dcx.marianny.Exercicio16;

import java.util.Objects;

public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String dataDeNascimento;

    public Funcionario( String nome, String cpf, String dataDeNascimento){
        this.nome = nome;
        this.cpf = cpf;
        this.dataDeNascimento = dataDeNascimento;

    }

    public String getNome(){
        return this.nome;
    }
    public String getCpf(){
        return this.cpf;
    }
    public String getDataDeNascimento(){
        return this.dataDeNascimento;
    }
    public void setNome(String novoNome){
        this.nome = novoNome;
    }
    public void setDataDeNascimento(String novaDataDeNascimento){
        this.dataDeNascimento = novaDataDeNascimento;
    }
    public void setcpf(String novoCpf){
        this.cpf = novoCpf;
    }
    public String toString (){
        return "Nome do funcionario: "+this.nome +"\nCPF do funcionario: "+this.cpf+"\nData de nascimento: "
                + this.dataDeNascimento;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(cpf, that.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
    public abstract double calcularSalario();
}
