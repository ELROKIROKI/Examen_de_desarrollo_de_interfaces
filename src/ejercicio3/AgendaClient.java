package ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class AgendaClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5150);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {

            System.out.println("Comandos: ADD <Nombre> <Telefono> | SEARCH <Nombre> | LIST | EXIT");

            while (teclado.hasNextLine()) {
                String comando = teclado.nextLine();
                salida.println(comando);

                String respuesta = entrada.readLine();
                if (respuesta == null) {
                    break;
                }
                System.out.println("Servidor -> " + respuesta);

                if (respuesta.equals("ADIOS")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo conectar con el servidor: " + e.getMessage());
        }
    }
}
