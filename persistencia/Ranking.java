package persistencia;
import jogo.Jogador;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;

public class Ranking{
    private static final String ARQUIVO = "ranking.dat";

    // carregar ranking
    @SuppressWarnings("unchecked")
    public static ArrayList<RegistroJogador>
    carregarRanking(){
        try{
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(ARQUIVO)
                    );

            ArrayList<RegistroJogador> ranking =
                    (ArrayList<RegistroJogador>)
                            in.readObject();

            in.close();

            return ranking;

        }catch (Exception e){

            return new ArrayList<>();
        }
    }
    public static void atualizarRanking(Jogador vencedor, Jogador perdedor){
        ArrayList<RegistroJogador> ranking =
                carregarRanking();

        RegistroJogador rv =buscarJogador(ranking,vencedor.getNome());

        RegistroJogador rp = buscarJogador( ranking, perdedor.getNome());

        rv.adicionarVitoria();

        rv.adicionarPontos(
                vencedor.getPontuacao()
        );

        rp.adicionarDerrota();

        rp.adicionarPontos(
                perdedor.getPontuacao()
        );

        ranking.sort(
                Comparator.comparingInt(RegistroJogador::getVitorias).reversed()
        );

        salvarRanking(ranking);
    }
    private static RegistroJogador buscarJogador(ArrayList<RegistroJogador> ranking, String nome){
        for(RegistroJogador r : ranking){
            if(r.getNome().equals(nome)){
                return r;
            }
        }
        RegistroJogador novo = new RegistroJogador(nome);
        ranking.add(novo);
        return novo;
    }

    private static void salvarRanking(ArrayList<RegistroJogador> ranking){
        try{
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQUIVO));
            out.writeObject(ranking);
            out.close();
        }catch(Exception e){
            System.out.println("Erro ao salvar ranking");
            e.printStackTrace();
        }
    }

    public static void mostrarRanking(){
        ArrayList<RegistroJogador> ranking = carregarRanking();
        System.out.println("===== RANKING =====");
        for(int i=0; i<ranking.size(); i++){
            System.out.println((i+1) + ". " + ranking.get(i));
        }
    }

    // mostrar posição jogador
    public static void mostrarPosicao(String nome){

        ArrayList<RegistroJogador> ranking = carregarRanking();

        for(int i=0; i<ranking.size(); i++){

            if(ranking.get(i).getNome().equals(nome)){
                System.out.println(nome+ " esta na posicao "+ (i+1));
                return;
            }
        }
    }
}