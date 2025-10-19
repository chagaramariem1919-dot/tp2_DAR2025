package serverPackage;
import java.io.*;


import java.net.*;

public class Server {

	public static void main(String[] args) {
		try {
			ServerSocket socketServer = new ServerSocket(1934);
			System.out.println("Le serveur attend la connexion d'un client");
			Socket socket = socketServer.accept();
			System.out.println("un client est connecte");
			//Flux d'entree
			InputStream is = socket.getInputStream() ;
			InputStreamReader isr= new InputStreamReader(is); 
			BufferedReader br = new BufferedReader(isr); 
			//Flux de sortie
			OutputStream os = socket.getOutputStream();
	        PrintWriter pw = new PrintWriter(os, true);
	        // Lecture de l’opération envoyée par le client
			String operation= br.readLine();
			System.out.println("Opération reçue : " + operation);
            // Calcul directement avec switch et double
            double resultat = 0;
            String[] m = operation.trim().split(" ");
            double a = Double.parseDouble(m[0]);   // premier nombre
            String op = m[1];                       // opérateur
            double b = Double.parseDouble(m[2]);   // deuxième nombre

            switch (op) {
                case "+": resultat = a + b; break;
                case "-": resultat = a - b; break;
                case "*": resultat = a * b; break;
                case "/": resultat = (b != 0) ? a / b : 0; break;
                default: 
                	pw.println("Erreur : opérateur non reconnu");
                	break; 
            }

            // Envoi du résultat au client
            pw.println("Résultat = " + resultat);

            // Fermeture
            socketServer.close();
            socket.close();
			
			
			
			
			
			
			
		}catch (IOException e) {
            e.printStackTrace();

	
		}

}}
