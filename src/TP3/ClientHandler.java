package TP3;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket socket;
    private int numero;

    public ClientHandler(Socket socket, int numero) {
        this.socket = socket;
        this.numero = numero;
    }

    @Override
    public void run() {
        String clientAddr = socket.getRemoteSocketAddress().toString();
        System.out.println("Démarrage du handler pour " + clientAddr + " (client n°" + numero + ")");

        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)) {

            out.println("Vous êtes le client n\u00B0" + numero);

            String ligne;
            while ((ligne = in.readLine()) != null) {
                System.out.println("[client n\u00B0" + numero + " - " + clientAddr + "] " + ligne);
                out.println("Serveur a reçu: " + ligne);
            }

            System.out.println("Client n\u00B0" + numero + " déconnecté.");
        } catch (IOException e) {
            System.err.println("Erreur handler client n\u00B0" + numero + " : " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {}
        }
    }
}
