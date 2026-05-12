package mapa;
import java.io.Serializable;
import jogo.Navio;
import ui.UI;

public class Mapa implements Serializable{
    private char[][] visivel;
    private char[][] interno;
    private int tamanho = 20;
    private Navio[][] navios;

    public Navio[][] getNavios(){
        return navios;
    }

    public Mapa() {
        visivel = new char[tamanho][tamanho];
        interno = new char[tamanho][tamanho];
        navios  = new Navio[tamanho][tamanho];
        inicializar();
    }

    private void inicializar() {
        for(int i=0;i<tamanho;i++){
            for(int j=0;j<tamanho;j++){
                visivel[i][j] = '~';
                interno[i][j] = 'V';
            }
        }
    }

    public void mostrarMatriz(char[][] matriz){
        for(char[] linha : matriz){
            for(char c : linha){
                String cell;
                if      (c == 'V') cell = UI.blue("~");
                else if (c == 'Y') cell = UI.red("✕");
                else               cell = UI.green(String.valueOf(c));
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    public char[][] getInterno() { return interno; }
    public char[][] getVisivel() { return visivel; }
}
