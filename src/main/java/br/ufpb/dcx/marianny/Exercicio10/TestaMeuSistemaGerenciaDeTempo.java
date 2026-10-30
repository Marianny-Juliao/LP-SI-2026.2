package br.ufpb.dcx.marianny.Exercicio10;

import java.util.ArrayList;
import java.util.List;

public class TestaMeuSistemaGerenciaDeTempo {
    public static void main(String[] args) {
        SistemaGerenciaDeTempo sistema = new MeuSistemaGerenciaDeTempo();
        sistema.cadastrarTarefa("Estudar LP", "Estudo", 120);
        sistema.cadastrarTarefa("Estudar LP", "Estudo", 80);
        sistema.cadastrarTarefa("Estudar Cálculo", "Estudo", 60);
        sistema.cadastrarTarefa("Estudar ADM", "Estudo", 20);
        System.out.println(sistema.calcularTempoTotalDeTarefasComDescricao("Estudar LP"));
        List<Tarefa> tarefasEstudo = sistema.pesquisarTarefasDaCategoria("Estudo");
        for (Tarefa f : tarefasEstudo) {
            System.out.println(f.toString());
        }
        List<Tarefa>categoriaEstudo =sistema.pesquisarTarefasDaCategoria("Estudo");
        for (Tarefa t:categoriaEstudo){
            System.out.println(t.getDescricao());

        }


    }
}

