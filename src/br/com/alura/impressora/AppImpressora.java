package br.com.alura.impressora;

public class AppImpressora {
    public static void main(String[] args) {
        var imp1 = new Impressora(1);
        var imp2 = new Impressora(2);

        Thread imprimir1 = new Thread(imp1);
        Thread imprimir2 = new Thread(imp2);

        imprimir1.setPriority(Thread.MAX_PRIORITY);
        imprimir2.setPriority(Thread.MIN_PRIORITY);

        imprimir1.start();
        imprimir2.start();

        try {
            imprimir1.join();
            imprimir2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
