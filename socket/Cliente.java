package socket;

import jogo.Jogo;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {

    public static void conectar(String ip) throws IOException, ClassNotFoundException {

        try (Socket socket = new Socket(ip, 5000)) {

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream  in  = new ObjectInputStream(socket.getInputStream());

            // Recebe estado inicial
            Jogo jogo = (Jogo) in.readObject();
            System.out.println("Conectado! Partida iniciada.");

            Scanner sc = new Scanner(System.in);

            while (!jogo.temVencedor()) {

                if (jogo.getTurno() == 2) {

                    jogo.mostrarMapas();
                    System.out.println("Seu turno (J2). Digite X:");
                    int x = sc.nextInt();
                    System.out.println("Digite Y:");
                    int y = sc.nextInt();

                    // Envia coordenadas ao servidor
                    out.writeInt(x);
                    out.writeInt(y);
                    out.flush();

                    // Recebe jogo atualizado
                    jogo = (Jogo) in.readObject();

                } else {
                    System.out.println("Aguardando jogada do adversario...");
                    jogo = (Jogo) in.readObject();
                }
            }

            jogo.mostrarVencedor();
        }
    }
}