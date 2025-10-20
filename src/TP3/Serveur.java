package TP3;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur {
    private static final int PORT = 1234;
    static int numero =0 ;

    public static void main(String[] args) {
        System.out.println("Serveur multi-thread démarré");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur à l'écoute sur le port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                 numero ++;
                System.out.println("Connexion acceptée -> " + clientSocket.getRemoteSocketAddress()
                        + " | client n°" + numero);

                ClientHandler handler = new ClientHandler(clientSocket, numero);
                Thread t = new Thread(handler);
                t.start();
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
