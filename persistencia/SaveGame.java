package persistencia;
import jogo.Jogo;
import java.io.*;

public class SaveGame{
    private static final String ARQUIVO = "partida.dat";

    public static void salvar(Jogo jogo){
        try{
            ObjectOutStream out = new ObjectOutputStream(new fileOutputStream(ARQUIVO));
            out.writeObject(jogo);
            out.close();
            System.out.println("partida salva com sucesso!");
        } catch(Exception e){
            System.out.println("erro ao salvar partida");
        }
        e.printStackTrace();
    }
    public static Jogo carregar(){
        try{
            ObjectInputStream in = new ObjectInputStream( new fileOutputStream(ARQUIVO));
            Jogo jogo = (Jogo) in.readObject();
            in.close();
            System.out.println("partida carregada!");
            return jogo;
        }catch(Exception e){
            System.out.println("Nenhuma partida encontrada!");
            return null;
        }
    }
}