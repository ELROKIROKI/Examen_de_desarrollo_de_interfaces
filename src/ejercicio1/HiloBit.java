package ejercicio1;

public class HiloBit implements Runnable {

    private int numero;
    private int posicion;
    private int[] bits;

    public HiloBit(int numero, int posicion, int[] bits) {
        this.numero = numero;
        this.posicion = posicion;
        this.bits = bits;
    }

    @Override
    public void run() {
        bits[posicion] = (numero >> posicion) & 1;
    }
}
