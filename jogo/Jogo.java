package jogo;
import java.io.Serializable;
import persistencia.SaveGame;
import persistencia.Ranking;
import embarcacoes.*;
import mapa.Posicionador;
import ui.UI;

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
            System.out.println(UI.boldRed("  ✗  Coordenada inválida!"));
            return;
        }

        Jogador atacante = turno == 1 ? jogador1 : jogador2;
        Jogador defensor = turno == 1 ? jogador2 : jogador1;

        char[][] mapaInterno = defensor.getMapa().getInterno();
        char[][] mapaAtaque  = atacante.getMapaAtaque().getMapa();

        if (jaAtacou(mapaAtaque, x, y)) {
            System.out.println(UI.yellow("  ⚠  Posição já atacada!"));
            return;
        }

        char posicao = mapaInterno[x][y];
        Navio navio  = defensor.getMapa().getNavios()[x][y];

        if (posicao != 'V' && posicao != 'Y') {

            mapaAtaque[x][y]  = 'X';
            mapaInterno[x][y] = 'Y';
            navio.acertar();

            System.out.println(UI.boldRed("  💥 ACERTOU! ") + atacante.getNome() + " acertou em (" + x + ", " + y + ")!");

            if (navio.destruido()) {
                atacante.pontuar();
                System.out.println(UI.boldRed("  🔥 NAVIO DESTRUÍDO! ")
                    + atacante.getNome() + " afundou um "
                    + navio.getEmbarcacao().getClass().getSimpleName() + "!");
            }

        } else {
            mapaAtaque[x][y] = '-';
            System.out.println(UI.blue("  🌊 ERROU! Tiro na água..."));
        }

        SaveGame.salvar(this);
        System.out.println(UI.gray("  [partida salva automaticamente]"));
        trocarTurno();
    }

    private boolean coordenadaValida(int x, int y) {
        return x >= 0 && y >= 0 && x < 20 && y < 20;
    }

    private boolean jaAtacou(char[][] mapaAtaque, int x, int y) {
        return mapaAtaque[x][y] == 'X' || mapaAtaque[x][y] == '-';
    }

    private void trocarTurno() {
        turno = turno == 1 ? 2 : 1;
    }

    public boolean temVencedor() {
        return jogador1.getPontuacao() >= 5 || jogador2.getPontuacao() >= 5;
    }

    public void mostrarVencedor(){
        Jogador vencedor = jogador1.getPontuacao() >= 5 ? jogador1 : jogador2;
        Jogador perdedor = jogador1.getPontuacao() >= 5 ? jogador2 : jogador1;

        System.out.println();
        System.out.println(UI.boldYellow("  ══════════════════════════════════════"));
        System.out.println(UI.boldYellow("  🏆  VITÓRIA: ") + UI.boldGreen(vencedor.getNome()));
        System.out.println(UI.boldYellow("  ══════════════════════════════════════"));
        System.out.println();

        Ranking.atualizarRanking(vencedor, perdedor);
        Ranking.mostrarRanking();
        Ranking.mostrarPosicao(vencedor.getNome());
    }

    public void mostrarMapas() {
        Jogador atual   = turno == 1 ? jogador1 : jogador2;
        char[][] radar   = atual.getMapaAtaque().getMapa();
        char[][] meuMapa = atual.getMapa().getInterno();
        int tam = 20;

        System.out.println();
        System.out.println(UI.boldCyan("  ════════════════════════════════════════════════════"));
        System.out.println(UI.boldCyan("  🎯  TURNO DE ") + UI.bold(atual.getNome().toUpperCase()));
        System.out.println(UI.boldCyan("  ════════════════════════════════════════════════════"));
        System.out.println();

        System.out.println("  Legenda:  "
            + UI.red("✕") + " acerto   "
            + UI.gray("·") + " erro   "
            + UI.blue("~") + " água   "
            + UI.green("a d s f b") + " navios");
        System.out.println();

        System.out.println("  " + UI.boldCyan("RADAR DE ATAQUES")
            + " - " + atual.getNome()
            + "                        "
            + UI.boldCyan("SEU MAPA")
            + " - " + atual.getNome());

        // column headers
        StringBuilder colHeader = new StringBuilder("     ");
        for (int j = 0; j < tam; j++) {
            colHeader.append(String.format("%-2d", j));
        }
        String ch = colHeader.toString();
        System.out.println("  " + ch + "     " + ch);

        // rows side by side
        for (int i = 0; i < tam; i++) {
            StringBuilder sb = new StringBuilder("  ");
            sb.append(String.format("%2d ", i));
            for (int j = 0; j < tam; j++) {
                sb.append(renderRadar(radar[i][j])).append(" ");
            }
            sb.append("   ");
            sb.append(String.format("%2d ", i));
            for (int j = 0; j < tam; j++) {
                sb.append(renderMapa(meuMapa[i][j])).append(" ");
            }
            System.out.println(sb);
        }

        System.out.println();
        System.out.println("  " + UI.bold(jogador1.getNome()) + ": "
            + UI.yellow(jogador1.getPontuacao() + "/5")
            + "   " + UI.bold(jogador2.getNome()) + ": "
            + UI.yellow(jogador2.getPontuacao() + "/5"));
        System.out.println();
    }

    private String renderRadar(char c) {
        if (c == 'X') return UI.red("✕");
        if (c == '-') return UI.gray("·");
        return UI.blue("~");
    }

    private String renderMapa(char c) {
        if (c == 'V') return UI.blue("~");
        if (c == 'Y') return UI.red("✕");
        return UI.green(String.valueOf(c));
    }

    public int getTurno() {
        return turno;
    }
}
