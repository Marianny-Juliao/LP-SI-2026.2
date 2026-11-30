package br.ufpb.dcx.marianny.exercicio15;

import java.util.List;
public class Atleta {
    private String codigo;
    private int idade;
    private List<Telefone> telefones;


    public Atleta(String codigo, int idade, List<Telefone> telefones) {
        this.codigo = codigo;
        this.idade = idade;
        this.telefones = telefones;

    }
    public void cadastraTelefone(Telefone tel) {
        this.telefones.add(tel);
    }
    public int getIdade(){

        return this.idade;
    }
    public String getCodigo(){

        return this.codigo;
    }

}

