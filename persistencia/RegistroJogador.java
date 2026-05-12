package persistencia;
import java.io.Serializable;
import ui.UI;

public class RegistroJogador implements Serializable{
    private String nome;
    private int vitorias;
    private int derrotas;
    private int pontos;

    public RegistroJogador(String nome){
        this.nome = nome;
    }

    public void adicionarVitoria()          { vitorias++; }
    public void adicionarDerrota()          { derrotas++; }
    public void adicionarPontos(int pontos) { this.pontos += pontos; }

    public String getNome()    { return nome; }
    public int getVitorias()   { return vitorias; }
    public int getDerrotas()   { return derrotas; }
    public int getPontos()     { return pontos; }

    @Override
    public String toString() {
        return UI.bold(nome)
            + " | V: " + UI.green(String.valueOf(vitorias))
            + " | D: " + UI.red(String.valueOf(derrotas))
            + " | Pts: " + UI.yellow(String.valueOf(pontos));
    }
}
