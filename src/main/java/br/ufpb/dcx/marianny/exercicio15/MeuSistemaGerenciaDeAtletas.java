package br.ufpb.dcx.marianny.exercicio15;

import java.util.ArrayList;
import java.util.List;
public class MeuSistemaGerenciaDeAtletas implements SistemaGerenciaDeAtletas {
    private List<Atleta> atletas;

    public MeuSistemaGerenciaDeAtletas() {
        this.atletas = new ArrayList<>();
    }
    public boolean existeAtleta (String codigoAtleta){
        for(Atleta a: this.atletas){
            if(a.getCodigo().equals(codigoAtleta)){
                return true;
            }
        }
     return false;
    }

    @Override
    public void cadastrarAtleta(String codigoAtleta, int idade, List<Telefone> telefones)
            throws AtletaJaExisteException {
        if (!existeAtleta(codigoAtleta)){
            Atleta novoAtleta = new Atleta (codigoAtleta, idade,telefones );
            this.atletas.add(novoAtleta);
        }else{
            throw new AtletaJaExisteException();
        }
    }

    @Override
    public List<Atleta> pesquisarAtletasComIdadeEntre(int idadeInferior, int idadeSuperior) {
        return List.of();
    }

    @Override
    public int pesquisarMaiorIdadeDosAtletas() {
        int maisVelho = 0;
        for(Atleta a : this.atletas){
            if(a.getIdade()>maisVelho){
                maisVelho =a.getIdade();
            }
        }
        return maisVelho;
    }

    public boolean cadastrarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
        for (Atleta a : this.atletas) {
            if (a.getCodigo().equals(codigoAtleta)) {
                a.cadastraTelefone(tel);
                return true;
            }
        }
        return false;
    }//… Outros métodos da classe

    @Override
    public boolean apagarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
        return false;
    }
}

