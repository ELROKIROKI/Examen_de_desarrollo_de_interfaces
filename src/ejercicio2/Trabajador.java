package ejercicio2;

public class Trabajador implements Runnable {

    private String nombre;
    private Impresora impresora;

    public Trabajador(String nombre, Impresora impresora) {
        this.nombre = nombre;
        this.impresora = impresora;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 2; i++) {
            impresora.imprimirDocumento(nombre, "Doc_" + nombre + "_" + i + ".pdf");
        }
    }
}
