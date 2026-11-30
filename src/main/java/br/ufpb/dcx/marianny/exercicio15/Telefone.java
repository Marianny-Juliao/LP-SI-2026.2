package br.ufpb.dcx.marianny.exercicio15;

public class Telefone {
    private String DDD;
    private String numero;
    private String tipo;

    public Telefone(String DDD, String numero, String tipo) {
        this.DDD = DDD;
        this.numero = numero;
        this.tipo = tipo;
    }

public String getDdd() {
    return this.DDD;
}

public String getNumero() {
    return this.numero;
}

public String getTipo() {
    return this.tipo;
}

}
