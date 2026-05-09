package mapa;
import java.io.Serializable;

public class MapaAtaque implements Serializable{
    private char[][] mapa;
    private int tamanho = 20;

    public MapaAtaque(){
        mapa = new char[tamanho][tamanho];
        inicializar();
    }

    private void inicializar(){
        for(int i=0; i<tamanho; i++){
            for(int j=0;j<tamanho;j++){
                mapa[i][j]= 'O';
            }
        }
    }
    public void mostar(){
        for(char[] linha: mapa){
            for(char c:linha){
                System.out.println(c+" ");
            }
            System.out.println();
        }
    }
    public char[][] getMapa(){
        return mapa;
    }
}