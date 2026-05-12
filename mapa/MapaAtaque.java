package mapa;
import java.io.Serializable;
import ui.UI;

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
                mapa[i][j]= '~';
            }
        }
    }

    public void mostrar(){
        for(char[] linha: mapa){
            for(char c: linha){
                String cell;
                if      (c == 'X') cell = UI.red("✕");
                else if (c == '-') cell = UI.gray("·");
                else               cell = UI.blue("~");
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    public char[][] getMapa(){
        return mapa;
    }
}
