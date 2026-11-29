package br.ufpb.dcx.marianny.bancoHeranca;

public class ContaEspecial extends Conta {

    private double creditoInicial;

    public ContaEspecial(String cpfTitular, String numeroConta, String numeroAgencia,
                          double saldo, double creditoInicial ){
        super(cpfTitular, numeroConta, numeroAgencia, saldo);
        this.creditoInicial = creditoInicial;
    }

    @Override
    public double getSaldoDisponivel() {
        return super.getSaldo() + this.creditoInicial;
    }

}
