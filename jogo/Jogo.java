package jogo;
import java.io.Serializable;
import persistencia.SaveGame;
import persistencia.Ranking;
import jogador.Jogador;

import embarcacoes.*;
import mapa.Posicionador;

public class Jogo implements Serializable{

    private Jogador jogador1;
    private Jogador jogador2;

    private int turno;

    public Jogo(Jogador jogador1, Jogador jogador2) {

        this.jogador1 = jogador1;
        this.jogador2 = jogador2;

        turno = 1;
    }

    public void iniciarPartida() {

        Posicionador p = new Posicionador();

        configurarMapa(jogador1, p);
        configurarMapa(jogador2, p);
    }

    private void configurarMapa(Jogador jogador,
                                Posicionador p) {

        // 2 porta aviões
        p.posicionarEmbarcacao(
                jogador.getMapa(),
                new PortaAvioes()
        );

        p.posicionarEmbarcacao(
                jogador.getMapa(),
                new PortaAvioes()
        );

        // 3 destroyers
        for (int i = 0; i < 3; i++) {

            p.posicionarEmbarcacao(
                    jogador.getMapa(),
                    new Destroyer()
            );
        }

        // 4 submarinos
        for (int i = 0; i < 4; i++) {

            p.posicionarEmbarcacao(
                    jogador.getMapa(),
                    new Submarino()
            );
        }

        // 5 fragatas
        for (int i = 0; i < 5; i++) {

            p.posicionarEmbarcacao(
                    jogador.getMapa(),
                    new Fragata()
            );
        }

        // 6 botes
        for (int i = 0; i < 6; i++) {

            p.posicionarEmbarcacao(
                    jogador.getMapa(),
                    new Bote()
            );
        }
    }

    public void atacar(int x, int y) {

        if (!coordenadaValida(x, y)) {

            System.out.println("Coordenada invalida!");
            return;
        }

        Jogador atacante;
        Jogador defensor;

        if (turno == 1) {

            atacante = jogador1;
            defensor = jogador2;

        } else {

            atacante = jogador2;
            defensor = jogador1;
        }

        char[][] mapaInterno =
                defensor.getMapa().getInterno();

        char[][] mapaAtaque =
                atacante.getMapaAtaque().getMapa();

        // verifica repetição
        if (jaAtacou(mapaAtaque, x, y)) {

            System.out.println("Posicao ja atacada!");
            return;
        }

        char posicao = mapaInterno[x][y];

        Navio navio =
                defensor.getMapa().getNavios()[x][y];

        // ACERTOU
        if (posicao != 'V' && posicao != 'Y') {

            mapaAtaque[x][y] = 'X';

            mapaInterno[x][y] = 'Y';

            navio.acertar();

            System.out.println("ACERTOU!");

            // destruiu navio
            if (navio.destruido()) {
                atacante.pontuar();
                System.out.println("Navio destruido: "+ navio.getEmbarcacao().getClass().getSimpleName());
            }
        } else {
            mapaAtaque[x][y] = '-';
            System.out.println("ERROU!");
        }
        SaveGame.salvar(this);
        trocarTurno();
    }

    // valida coordenadas
    private boolean coordenadaValida(int x, int y) {
        return x >= 0 && y >= 0 && x < 20 && y < 20;
    }

    // verifica se posição já foi atacada
    private boolean jaAtacou(char[][] mapaAtaque, int x, int y) {
        return mapaAtaque[x][y] == 'X' || mapaAtaque[x][y] == '-';
    }

    // troca turno
    private void trocarTurno() {
        if (turno == 1) {
            turno = 2;
        } else {
            turno = 1;
        }
    }

    // verifica vencedor
    public boolean temVencedor() {
        return jogador1.getPontuacao() >=5 || jogador2.getPontuacao() >= 5;
    }

    // mostra vencedor
    public void mostrarVencedor(){
        Jogador vencedor;
        Jogador perdedor;

        if(jogador1.getPontuacao() >= 5){

            vencedor = jogador1;
            perdedor = jogador2;

        }else{

            vencedor = jogador2;
            perdedor = jogador1;
        }

        System.out.println(
                "Vencedor: "
                + vencedor.getNome()
        );

        Ranking.atualizarRanking(
                vencedor,
                perdedor
        );

        Ranking.mostrarRanking();

        Ranking.mostrarPosicao(
                vencedor.getNome()
        );
    }

    // mostra mapas
    public void mostrarMapas() {
        System.out.println();
        System.out.println("===== MAPA JOGADOR "+ jogador1.getNome()+ " =====");
        System.out.println("Radar de ataques:");
        jogador1.getMapaAtaque().mostrar();
        System.out.println();
        System.out.println("Mapa interno:");
        jogador1.getMapa().mostrarMatriz(jogador1.getMapa().getInterno());
        System.out.println();
        System.out.println("Pontuacao: "+ jogador1.getPontuacao());
        System.out.println();
        System.out.println("===== MAPA JOGADOR "+ jogador2.getNome()+ " =====");
        System.out.println("Radar de ataques:");
        jogador2.getMapaAtaque().mostrar();
        System.out.println();
        System.out.println("Mapa interno:");
        jogador2.getMapa().mostrarMatriz(jogador2.getMapa().getInterno());
        System.out.println();
        System.out.println("Pontuacao: "+ jogador2.getPontuacao());
        System.out.println();
    }

    public int getTurno() {
        return turno;
    }
}