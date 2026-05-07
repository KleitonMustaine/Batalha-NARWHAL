public abstract class Embarcacao {
    protected  int tamanho;
    protected char simbolo;

    public int getTamannho() {return  tamanho;}
    public char getSimbolo(){return  simbolo;}

}

public class PortaAvioes extends Embarcacao{
    public PortaAvioes(){
        tamanho = 8;
        simbolo = 'a';
    }
}

