import java.io.IOException;
import java.util.Scanner;
import jogo.Jogador;
import jogo.Jogo;
import persistencia.SaveGame;
import socket.Servidor;
import socket.Cliente;

public class App {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        try(Scanner sc = new Scanner(System.in)){

            System.out.println("1 - Jogar local");
            System.out.println("2- Hospedar Partida");
            System.out.println("3 - Entrar na partida");
            System.out.println("4 - Continuar partida salva");

            int op = sc.nextInt();

            Jogo jogo;

            if(op == 1){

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

            }



            else if(op == 2){

                Servidor.iniciar();
                return;

               
            }
            else if(op == 3){

                System.out.println("Ip do Servidor");
                String ip = sc.next();
                Cliente.conectar(ip);
                return;
            }

            
            else{

                jogo = SaveGame.carregar();

                if(jogo == null){
                    System.out.println("Nenhuma partida salva encontrada!");
                    return;
                }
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