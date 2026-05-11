import java.util.Scanner;
import jogo.Jogador;
import jogo.Jogo;
import persistencia.SaveGame;

public class App {

    public static void main(String[] args) {

        try(Scanner sc = new Scanner(System.in)){

            System.out.println("1 - Nova partida");
            System.out.println("2 - Continuar partida");

            int op = sc.nextInt();

            Jogo jogo;

            if(op == 2){

                jogo = SaveGame.carregar();

                if(jogo == null){

                    System.out.println(
                            "Criando nova partida..."
                    );

                    Jogador j1 =
                            new Jogador("Player1");

                    Jogador j2 =
                            new Jogador("Player2");

                    jogo = new Jogo(j1, j2);

                    jogo.iniciarPartida();
                }

            }else{

                Jogador j1 =
                        new Jogador("Player1");

                Jogador j2 =
                        new Jogador("Player2");

                jogo = new Jogo(j1, j2);

                jogo.iniciarPartida();
            }

            while(!jogo.temVencedor()){

                jogo.mostrarMapas();

                System.out.println(
                        "Turno do jogador "
                        + jogo.getTurno()
                );

                System.out.println("Digite X:");
                int x = sc.nextInt();

                System.out.println("Digite Y:");
                int y = sc.nextInt();

                jogo.atacar(x, y);
            }

            jogo.mostrarVencedor();
        }
    }
}