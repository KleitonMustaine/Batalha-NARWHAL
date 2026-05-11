package jogo;
import mapa.Mapa;
import mapa.MapaAtaque;
import java.io.Serializable;

public class Jogador implements Serializable{
    private String nome;
    private int pontuacao;
    private Mapa mapa;
    private MapaAtaque mapaAtaque;

    public Jogador(String nome){
        this.nome = nome;
        this.pontuacao = 0;
        mapa = new Mapa();
        mapaAtaque = new MapaAtaque();
    }

    public void pontuar(){
        pontuacao++;
    }

    public int getPontuacao(){
        return pontuacao;
    }

    public String getNome(){
        return nome;
    }
    
    public Mapa getMapa(){
        return mapa;
    }

    public MapaAtaque getMapaAtaque(){
        return mapaAtaque;
    }
}
