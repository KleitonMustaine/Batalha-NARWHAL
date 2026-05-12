import java.io.IOException;
import java.util.Scanner;
import jogo.Jogador;
import jogo.Jogo;
import persistencia.SaveGame;
import socket.Servidor;
import socket.Cliente;
import ui.UI;

public class App {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        try(Scanner sc = new Scanner(System.in)){

            System.out.println();
            System.out.println(UI.boldYellow("  ⚓  BATALHA NAVAL  ⚓"));
            System.out.println(UI.boldYellow("  ─────────────────────────────"));
            System.out.println();
            System.out.println(UI.cyan("  [1]") + " Jogar local");
            System.out.println(UI.cyan("  [2]") + " Hospedar Partida");
            System.out.println(UI.cyan("  [3]") + " Entrar na partida");
            System.out.println(UI.cyan("  [4]") + " Continuar partida salva");
            System.out.println();
            System.out.println(UI.bold("  Opção:"));

            int op = sc.nextInt();

            Jogo jogo;

            if(op == 1){

                jogo = SaveGame.carregar();

                if(jogo == null){
                    sc.nextLine(); // consume newline after nextInt

                    System.out.println(UI.cyan("  Nome do Jogador 1") + " (Enter para 'Jogador 1'):");
                    String nome1 = sc.nextLine().trim();
                    if (nome1.isEmpty()) nome1 = "Jogador 1";

                    System.out.println(UI.cyan("  Nome do Jogador 2") + " (Enter para 'Jogador 2'):");
                    String nome2 = sc.nextLine().trim();
                    if (nome2.isEmpty()) nome2 = "Jogador 2";

                    System.out.println(UI.gray("  Criando nova partida..."));

                    Jogador j1 = new Jogador(nome1);
                    Jogador j2 = new Jogador(nome2);
                    jogo = new Jogo(j1, j2);
                    jogo.iniciarPartida();
                }

            } else if(op == 2){

                Servidor.iniciar();
                return;

            } else if(op == 3){

                System.out.println("  Ip do Servidor:");
                String ip = sc.next();
                Cliente.conectar(ip);
                return;

            } else {

                jogo = SaveGame.carregar();

                if(jogo == null){
                    System.out.println(UI.boldRed("  Nenhuma partida salva encontrada!"));
                    return;
                }
            }

            while(!jogo.temVencedor()){

                jogo.mostrarMapas();

                System.out.println(UI.bold("  Coordenada X:"));
                int x = sc.nextInt();

                System.out.println(UI.bold("  Coordenada Y:"));
                int y = sc.nextInt();

                jogo.atacar(x, y);
            }

            jogo.mostrarVencedor();
        }
    }
}
