package jogo;
import java.io.Serializable;
import embarcacoes.Embarcacao;

public class Navio implements Serializable{

    private static int contador = 1;
    private int id;
    private Embarcacao embarcacao;
    private int partesRestantes;
    public Navio(Embarcacao embarcacao){
        this.embarcacao = embarcacao;
        this.partesRestantes = embarcacao.getTamanho();
        this.id = contador++;
    }

    public void acertar(){
        partesRestantes--;
    }

    public boolean destruido(){
        return partesRestantes <= 0;
    }

    public int getId(){
        return id;
    }

    public Embarcacao getEmbarcacao(){
        return embarcacao;
    }

    public int getPartesRestantes(){
        return partesRestantes;
    }
}