package br.ufpb.dcx.marianny.Exercicio16;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProgramaFuncionarios {
    public static void main(String[] args){
        GravadorDeFuncionariosHoristas gravador = new GravadorDeFuncionariosHoristas();
        List<FuncionarioHorista> funcionariosHoristas = new ArrayList<>();
        Scanner leitor = new Scanner(System.in);
        System.out.println("ARQUIVO DE FUNCIONARIOS HORISTAS");
        try {
            funcionariosHoristas = gravador.recuperarFuncionarios();
            System.out.println("Funcionarios Horistas carregados do arquivo: ");
            for (FuncionarioHorista f : funcionariosHoristas) {
                System.out.println(f);

            }
        } catch (IOException e) {
            System.out.println("Nenhum dado foi encontrado ainda. Iniciando lista vazia.");
        }
        System.out.println("Quantos funcionarios horistas deseja cadastrar?");
        int funcionarios = Integer.parseInt(leitor.nextLine());
        int cont = 0;
        while (cont < funcionarios) {

            System.out.println("Digite o nome do funcionario: ");
            String nome = leitor.nextLine();
            System.out.println("Digite o CPF do funcionario: ");
            String cpf = leitor.nextLine();
            System.out.println("Digite a data de nascimento do funcionario: ");
            String dataDeNascimento = leitor.nextLine();
            System.out.println("Digite o valor por hora trabalhada: ");
            double valorHoras = Double.parseDouble(leitor.nextLine());
            System.out.println("Digite as horas trabalhadas: ");
            int horas = Integer.parseInt(leitor.nextLine());
            FuncionarioHorista novoFuncionario = new FuncionarioHorista(nome, cpf, dataDeNascimento, valorHoras, horas);
            funcionariosHoristas.add(novoFuncionario);
            cont ++;
        }
        try{
            gravador.gravarFuncionarioHorista(funcionariosHoristas);
            System.out.println("Listas de funcionarios horistas salva!");
        }catch(IOException e){
                System.out.println("Lista de funcionarios horistas não cadastrada: "+ e.getMessage());

        }

        leitor.close();
        }

    }



