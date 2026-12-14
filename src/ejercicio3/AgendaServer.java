package ejercicio3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class AgendaServer {

    private static final int PUERTO = 5150;

    public static void main(String[] args) {
        ConcurrentHashMap<String, String> agenda = new ConcurrentHashMap<>();
        agenda.put("Ana", "600111222");
        agenda.put("Luis", "600333444");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("AgendaServer TCP escuchando en puerto " + PUERTO);

            while (true) {
                Socket cliente = servidor.accept();
                new Thread(new ManejadorCliente(cliente, agenda)).start();
            }
        } catch (IOException e) {
            System.out.println("Error del servidor: " + e.getMessage());
        }
    }
}