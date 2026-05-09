package persistencia;
import jogador.Jogador;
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