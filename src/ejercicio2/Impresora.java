package ejercicio2;

public class Impresora {

    private boolean ocupada = false;

    public synchronized void imprimirDocumento(String usuario, String documento) {
        try {
            while (ocupada) {
                wait();
            }
            ocupada = true;

            System.out.println(usuario + " imprimiendo " + documento + "...");
            Thread.sleep(700);
            System.out.println("Fin de impresión: " + documento + " (" + usuario + ")");

            ocupada = false;
            notifyAll();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
