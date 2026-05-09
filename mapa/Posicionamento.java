/*package mapa;
public boolean Posicionamento(Mapa mapa, int x, int y, int dx, int dy, Embarcacao e){
    for(int i=0;i<e.getTamanho();i++){
        int nx = x + i*dx;
        int ny = y + i*dy;

        if(nx < 0 || ny < 0 || nx >= 20 || ny >= 20)
            return false;

        if(mapa.getInterno()[nx][ny] != 'V')
            return false;

        // verificar adjacentes
        for(int a=-1;a<=1;a++){
            for(int b=-1;b<=1;b++){
                int ax = nx + a;
                int ay = ny + b;
                if(ax>=0 && ay>=0 && ax<20 && ay<20){
                    if(mapa.getInterno()[ax][ay] != 'V')
                        return false;
                }
            }
        }
    }
    return true;
}*/
