package ejercicio1;

import java.util.Scanner;

public class ConversorBinario {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("introduzca el numero que desea combertir a binario: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("El número debe ser positivo.");
            return;
        }

        int totalBits = 1;
        while ((numero >> totalBits) > 0) {
            totalBits++;
        }

        int[] bits = new int[totalBits];
        Thread[] hilos = new Thread[totalBits];

        for (int i = 0; i < totalBits; i++) {
            hilos[i] = new Thread(new HiloBit(numero, i, bits));
            hilos[i].start();
        }

        for (int i = 0; i < totalBits; i++) {
            hilos[i].join();
        }

        String binario = "";
        for (int i = totalBits - 1; i >= 0; i--) {
            binario += bits[i];
        }

        System.out.println("El número " + numero + " en binario es " + binario);

    }
}
