package mapa;
import embarcacoes.Embarcacao;
import java.util.Random;
import jogo.Navio;

public class Posicionador{
    private Random random = new Random();

    private int[][] direcoes = {
        {0,1}, //horizontal
        {1,0}, //vertical
        {1,1}  //diagonal 
    };

    public void posicionarEmbarcacao(Mapa mapa, Embarcacao e){
        boolean colocado = false;

        while(!colocado){
            int x = random.nextInt(20);
            int y = random.nextInt(20);

            int[] dir = direcoes[random.nextInt(direcoes.length)];

            int dx = dir[0];
            int dy = dir[1];

            if(podePosicionar(mapa, x, y, dx, dy, e)){
                Navio navio = new Navio(e);
                for(int i =0; i<e.getTamanho(); i++){
                    int nx = x + i*dx;
                    int ny = y + i*dy;
                    mapa.getInterno()[nx][ny] = e.getSimbolo();
                    mapa.getNavios()[nx][ny]=navio;
                }
                colocado = true;
            }
        }
    }
    public boolean podePosicionar(Mapa mapa, int x, int y, int dx, int dy, Embarcacao e){
        for(int i=0; i<e.getTamanho(); i++){
            int nx = x + i*dx;
            int ny = y + i*dy;

            //pra nao mandar para fora do mapa
            if(nx<0 || ny<0 ||nx >=20 || ny>=20){
                return false;
            }
            //posicao ocupada
            if(mapa.getInterno()[nx][ny]!='V'){
                return false;
            }
            //verifica adjacentes
            for(int a =-1; a<=1; a++){
                for(int b=-1;b<=1;b++){
                    int ax = nx+a;
                    int by = ny+b;

                    if(ax>=0 && by>=0 && ax <20 && by <20){
                        if(mapa.getInterno()[ax][by] !='V'){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}