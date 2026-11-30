package br.ufpb.dcx.marianny.Exercicio16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.io.FileReader;

    public class GravadorDeFuncionariosHoristas {

        public static final String NOME_ARQUIVO_FUNCIONARIOS_DEFAULT = "funcionariosHoristas.txt";

        private String nomeArquivoFuncionarios;

        public GravadorDeFuncionariosHoristas(String nomeArquivo){
            this.nomeArquivoFuncionarios = nomeArquivo;
        }

        public GravadorDeFuncionariosHoristas(){
            this(NOME_ARQUIVO_FUNCIONARIOS_DEFAULT);
        }

        public List<FuncionarioHorista> recuperarFuncionarios() throws IOException {
            List<FuncionarioHorista> funcionarios = new LinkedList<>();
            BufferedReader leitor = null;
            try {
                leitor = new BufferedReader(new FileReader(this.nomeArquivoFuncionarios));
                boolean terminou = false;
                while (!terminou){
                    String linhaLida = leitor.readLine();
                    if (linhaLida!=null) {
                        String[] dados = linhaLida.split("###");
                        String nome = dados[0];
                        String cpf = dados[1];
                        String dataDeNascimento = dados[2];
                        double valorHora = Double.parseDouble(dados[3]) ;
                        int horasTrabalhadas = Integer.parseInt(dados[4]);

                        FuncionarioHorista funcionarioHorista = new FuncionarioHorista(nome, cpf, dataDeNascimento,valorHora,horasTrabalhadas);
                        funcionarios.add(funcionarioHorista);
                    } else {
                        terminou = true;
                    }
                }
                return funcionarios;
            } finally{
                if (leitor!=null){
                    leitor.close();
                }
            }
        }

        public void gravarFuncionarioHorista(List<FuncionarioHorista> funcionariosHoristas)
                throws IOException {
            BufferedWriter escritor = null;
            try {
                escritor = new BufferedWriter(new FileWriter(this.nomeArquivoFuncionarios));
                for (FuncionarioHorista f: funcionariosHoristas){
                    escritor.write(f.getNome()+"###"+f.getCpf()+"###"+f.getDataDeNascimento()
                            +"###"+f.getValorHora()+"###"+f.getHorasTrabalhadas()+"\n");
                }
            } finally {
                if (escritor!=null){
                    escritor.close();
                }
            }

        }


    }

