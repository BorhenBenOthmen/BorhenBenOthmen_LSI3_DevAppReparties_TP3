package TP3;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 1234)) {
            System.out.println("Connecté au serveur : " + socket.getRemoteSocketAddress());

            try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                 ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                 Scanner scanner = new Scanner(System.in)) {

                System.out.println(in.readUTF());

                while (true) {
                    System.out.print("Entrer une opération (ex: 4 + 2) ou '0' pour quitter : ");
                    String ligne = scanner.nextLine();

                    if (ligne.equalsIgnoreCase("0")) break;

                    String[] parts = ligne.split(" ");
                    if (parts.length != 3) {
                        System.out.println("Format invalide. Utilisez: nombre opérateur nombre");
                        continue;
                    }

                    try {
                        double a = Double.parseDouble(parts[0]);
                        String op = parts[1];
                        double b = Double.parseDouble(parts[2]);

                        Operation operation = new Operation(a, b, op);
                        out.writeObject(operation);
                        out.flush();

                        String resultat = (String) in.readObject();
                        System.out.println("-> " + resultat);

                    } catch (NumberFormatException e) {
                        System.out.println("Erreur: opérandes invalides.");
                    }
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur client : " + e.getMessage());
        }
    }
}
