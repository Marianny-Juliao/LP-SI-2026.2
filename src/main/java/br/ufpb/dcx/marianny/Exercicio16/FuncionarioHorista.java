package br.ufpb.dcx.marianny.Exercicio16;

public class FuncionarioHorista extends Funcionario{

    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioHorista(String nome, String cpf, String dataDeNascimento,double valorHora,
                              int horasTrabalhadas  ){
       super(nome,cpf,dataDeNascimento);
       this.valorHora = valorHora;
       this.horasTrabalhadas = horasTrabalhadas;

    }
    public double getValorHora(){
        return this.valorHora;
    }
    public int getHorasTrabalhadas(){
        return this.horasTrabalhadas;
    }
    public void setValorHora(double novoValorHora){
        this.valorHora= novoValorHora ;
    }
    public void setHorasTrabalhadas(int novasHorasTrabalhadas){
        this.horasTrabalhadas= novasHorasTrabalhadas;
    }

    @Override
    public double calcularSalario() {
         return valorHora* horasTrabalhadas;

    }
    public String toString(){
        return super.toString() + "\nHoras Trabalhadas: "+this.horasTrabalhadas+
                "\nValor por cada hora trabalhada: R$"+ this.valorHora+ "\nValor do salario: R$"+ calcularSalario();
    }


}
