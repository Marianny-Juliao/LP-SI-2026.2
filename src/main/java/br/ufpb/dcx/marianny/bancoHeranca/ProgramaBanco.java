package br.ufpb.dcx.marianny.bancoHeranca;

import java.util.LinkedList;

public class ProgramaBanco {
    public static void main(String[] args) {
        SistemaBanco meuBanco = new BancoList("Blue's Bank", "123/456",
                new LinkedList<Conta>());
        Conta contaUm = new ContaEspecial("434454-74", "333-9",
                "44-3", 0.0,  300.00);
        meuBanco.abrirConta(contaUm);

        if(contaUm.getSaldo() == 300){
            System.out.println("O saldo da conta é 300");
        }else{
            System.out.println("O saldo da conta não é 300");
        }

        Conta contaDois = new ContaEspecial("434454-74", "333-9",
                "444-5", 0.0,  1000);
        meuBanco.abrirConta(contaDois);
        meuBanco.sacarDeConta("333-9", "444-5", 10);
        System.out.println(meuBanco.consultarSaldoDisponivelDeConta(
                "333-9", "444-5"));
        System.out.println(meuBanco.pesquisarContasDoCliente("434454-74").size());
    }
}
