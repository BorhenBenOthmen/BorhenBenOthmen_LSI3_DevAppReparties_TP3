package TP3;

import java.io.*;
import java.net.*;
public class Client {
    public static void main(String[] args) {

        System.out.println("Client -> tentative de connexion à " + "localhost" + ":" +1234);

        try  {
            Socket socket = new Socket("localhost", 1234);
            System.out.println("Je suis un client connecté au serveur " + socket.getRemoteSocketAddress());


            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                String msgServeur = in.readLine();
                System.out.println("Serveur: " + msgServeur);

                System.out.println("Tapez des messages à envoyer au serveur :");
                String ligne;
                while ((ligne = clavier.readLine()) != null) {
                    out.println(ligne);
                    String reponse = in.readLine();
                    if (reponse == null) break;
                    System.out.println("Réponse: " + reponse);
                }
            }

        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erreur E/S: " + e.getMessage());
        }

        System.out.println("Client terminé.");
    }
}
