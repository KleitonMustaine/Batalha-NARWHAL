package persistencia;
import jogo.Jogador;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import ui.UI;

public class Ranking{
    private static final String ARQUIVO = "ranking.dat";

    @SuppressWarnings("unchecked")
    public static ArrayList<RegistroJogador> carregarRanking(){
        try{
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(ARQUIVO)
                    );

            ArrayList<RegistroJogador> ranking =
                    (ArrayList<RegistroJogador>) in.readObject();

            in.close();
            return ranking;

        }catch (Exception e){
            return new ArrayList<>();
        }
    }

    public static void atualizarRanking(Jogador vencedor, Jogador perdedor){
        ArrayList<RegistroJogador> ranking = carregarRanking();

        RegistroJogador rv = buscarJogador(ranking, vencedor.getNome());
        RegistroJogador rp = buscarJogador(ranking, perdedor.getNome());

        rv.adicionarVitoria();
        rv.adicionarPontos(vencedor.getPontuacao());

        rp.adicionarDerrota();
        rp.adicionarPontos(perdedor.getPontuacao());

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
            System.out.println(UI.red("  Erro ao salvar ranking"));
        }
    }

    public static void mostrarRanking(){
        ArrayList<RegistroJogador> ranking = carregarRanking();
        System.out.println();
        System.out.println(UI.boldYellow("  ═══════════════════════════════════════"));
        System.out.println(UI.boldYellow("        🏅 RANKING"));
        System.out.println(UI.boldYellow("  ═══════════════════════════════════════"));
        String[] medals = {"🥇", "🥈", "🥉"};
        for(int i = 0; i < ranking.size(); i++){
            String pos = i < medals.length ? medals[i] : "  " + (i + 1) + ".";
            System.out.println("  " + pos + " " + ranking.get(i));
        }
        System.out.println();
    }

    public static void mostrarPosicao(String nome){
        ArrayList<RegistroJogador> ranking = carregarRanking();
        for(int i = 0; i < ranking.size(); i++){
            if(ranking.get(i).getNome().equals(nome)){
                System.out.println(UI.boldCyan("  ★ ") + nome
                    + UI.bold(" está na posição #" + (i + 1)) + " do ranking!");
                return;
            }
        }
    }
}
