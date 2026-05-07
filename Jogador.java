public class Jogador {

    private String nome;
    private int pontuacao;

    public Jogador(String nome){
        this.nome = nome;
    }

    public void pontuar(){
        pontuacao++;
    }
    public int getPontuação(){
        return pontuacao;
    }
    public String getNome(){
        return nome;
    }

}
