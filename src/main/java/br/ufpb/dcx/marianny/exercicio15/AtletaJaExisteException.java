package br.ufpb.dcx.marianny.exercicio15;

public class AtletaJaExisteException extends Exception{
    public AtletaJaExisteException(String mensagem){

        super(mensagem);
    }
    public AtletaJaExisteException(){

        super("Erro: Atleta já existe.");
    }
}
