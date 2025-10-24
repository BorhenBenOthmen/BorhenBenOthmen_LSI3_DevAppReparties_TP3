package TP3;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket socket;
    private int numero;
    private static int compteurGlobal = 0;

    public ClientHandler(Socket socket, int numero) {
        this.socket = socket;
        this.numero = numero;
    }

    @Override
    public void run() {
        String clientAddr = socket.getRemoteSocketAddress().toString();
        System.out.println("Handler lancé pour le client n°" + numero + " -> " + clientAddr);

        try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

            out.writeUTF("Vous êtes le client n°" + numero);
            out.flush();

            Operation op;
            while ((op = (Operation) in.readObject()) != null) {
                String reponse;

                // Vérification de validité de l'opération
                if (!op.isValid()) {
                    reponse = "Erreur : opérateur invalide (" + op.getOperateur() + ")";
                } else if (op.getOperateur().equals("/") && op.getOp2() == 0) {
                    reponse = "Erreur : division par zéro interdite.";
                } else {
                    double resultat = calculer(op);
                    synchronized (ClientHandler.class) {
                        compteurGlobal++;
                        System.out.println("Opération n°" + compteurGlobal + " traitée par le client n°" + numero);
                    }
                    reponse = "Résultat: " + resultat;
                }

                out.writeObject(reponse);
                out.flush();
            }

        } catch (EOFException e) {
            System.out.println("Client n°" + numero + " déconnecté.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur client n°" + numero + " : " + e.getMessage());
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
        }
    }

    private double calculer(Operation op) {
        return switch (op.getOperateur()) {
            case "+" -> op.getOp1() + op.getOp2();
            case "-" -> op.getOp1() - op.getOp2();
            case "*" -> op.getOp1() * op.getOp2();
            case "/" -> op.getOp1() / op.getOp2();
            default -> Double.NaN;
        };
    }
}
