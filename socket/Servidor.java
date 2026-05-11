package socket;

import jogo.jogo;
import jogo.Jogador;
import jogo.Jogo;
import persistencia.SaveGame;

import java.io.*;
import java.net.*;

public class Servidor {

    private static final int PORTA = 5000;

    public static void iniciar() throws IOException, ClassNotFoundException{

        System.out.println("Aguardando Jogador 2 conectar...");

        try (ServerSocket serverSocket = new ServerSocket(PORTA)){

            Socket clienteSocket = serverSocket.accept();
            System.out.println("Jogador 2 Conectou");

            ObjectOutputStream out = new ObjectOutputStream(clienteSocket.getOutputStream());
            ObjectInputStream  in  = new ObjectInputStream(clienteSocket.getInputStream());
            
            Jogador j1 = new Jogador("Player1");
            Jogador j2 = new Jogador("Player2");
            Jogo jogo  = new Jogo(j1, j2);
            jogo.iniciarPartida();

            out.writeObject(jogo);
            out.flush();

            java.util.Scanner sc = new java.util.Scanner(System.in);
            
            while(!jogo.temVencedor()){

                if(jogo.getTurno() == 1){

                    jogo.mostrarMapas();
                    System.out.println("Seu turno (J1). Digite X: ");
                    int x = sc.nextInt();
                    System.out.println("Digite Y:");
                    int y = sc.nextInt();

                    jogo.atacar(x, y);

                    out.reset();
                    out.writeObject(jogo);
                    out.flush();
                }else{
                    System.out.println("Aguardando Jogada do Adversario...");

                    int x = in.readInt();
                    int y = in.readInt();

                    jogo.atacar(x, y);

                    out.reset();
                    out.writeObject(jogo);
                    out.flush();
                }
            }
            jogo.mostrarVencedor();
        }
    }

}
