package br.ufpb.dcx.marianny.bancoHeranca;


public class ContaSimples extends Conta {

    public ContaSimples(String cpf, String numC,
                        String numAg, double saldo) {
        super(cpf, numC, numAg, saldo);
    }

    // está dando erro na parte: @Override e não entendo o porque
    @Override
    public double getSaldoDisponivel() {

        return super.getSaldo();
    }


}