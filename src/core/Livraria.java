package core;

import model.Impressao;
import model.Publicacao;

import java.util.ArrayList;

public class Livraria {
    private final String nome;
    private final ArrayList<Impressao> estoque;

    public Livraria(String nome) {
        this.nome = nome;
        this.estoque = new ArrayList<Impressao>();
    }

    public void addEstoque(Publicacao publicacao){
        this.estoque.add(new Impressao(publicacao));
    }

    public void addEstoque(Publicacao publicacao, int quantidade){
        for (int i = 0; i < quantidade; i++){
            this.addEstoque(publicacao);
        }
    }

    public long getExemplares(Publicacao pub) {
        return (int) this.estoque.stream()
                .filter(imp -> imp.getPublicacao().equals(pub))
                .count();
    }


    public Impressao vende(Publicacao publicacao){
        if (getExemplares(publicacao) == 0) {
            return null;
        }
        int idx = estoque.indexOf(new Impressao(publicacao));
        return (idx >= 0) ? estoque.remove(idx) : null;
    }
}
