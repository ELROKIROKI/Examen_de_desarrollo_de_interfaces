package ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class ManejadorCliente implements Runnable {

    private Socket socket;
    private ConcurrentHashMap<String, String> agenda;

    public ManejadorCliente(Socket socket, ConcurrentHashMap<String, String> agenda) {
        this.socket = socket;
        this.agenda = agenda;
    }

    @Override
    public void run() {
        try (Socket s = socket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter salida = new PrintWriter(s.getOutputStream(), true)) {

            String linea;
            while ((linea = entrada.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+");
                String comando = partes[0].toUpperCase();

                if (comando.equals("ADD") && partes.length == 3) {
                    agenda.put(partes[1], partes[2]);
                    salida.println("OK_GUARDADO");

                } else if (comando.equals("SEARCH") && partes.length == 2) {
                    String telefono = agenda.get(partes[1]);
                    if (telefono != null) {
                        salida.println("TELEFONO: " + telefono);
                    } else {
                        salida.println("NO_ENCONTRADO");
                    }

                } else if (comando.equals("LIST") && partes.length == 1) {
                    salida.println(listar());

                } else if (comando.equals("EXIT") && partes.length == 1) {
                    salida.println("ADIOS");
                    break;

                } else {
                    salida.println("COMANDO_NO_VALIDO");
                }
            }
        } catch (IOException e) {
            System.out.println("Error con un cliente: " + e.getMessage());
        }
    }

    private String listar() {
        String resultado = "";
        for (String nombre : agenda.keySet()) {
            if (!resultado.isEmpty()) {
                resultado += "; ";
            }
            resultado += nombre + ": " + agenda.get(nombre);
        }
        return resultado.isEmpty() ? "AGENDA_VACIA" : resultado;
    }
}
