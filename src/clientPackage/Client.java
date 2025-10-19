package clientPackage;
import java.io.*;


import java.net.*;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) {
		try {
			 Socket socket = new Socket("localhost", 1934);
			 System.out.println("je suis connectee au serveur");
			 //Flux de sortie
			 OutputStream os = socket.getOutputStream();
			 PrintWriter pw = new PrintWriter(os, true);
			 //Flux d'entree
			 InputStream is = socket.getInputStream();
	         InputStreamReader isr = new InputStreamReader(is);
	         BufferedReader br = new BufferedReader(isr);
	         // Scanner pour lire l'opération depuis le clavier
	         Scanner sc = new Scanner(System.in);
	         System.out.print("Entrez une opération: ");
	         String operation = sc.nextLine();
			 pw.println( operation);
			 // Lecture du résultat envoyé par le serveur
	         String resultat = br.readLine();
	         System.out.println("Réponse du serveur : " + resultat);
			 // Fermeture des flux et du socket
	         socket.close();
	         sc.close();
			 
		
		

	

		}catch (IOException e) {
            e.printStackTrace();
		 
		
	}}}
