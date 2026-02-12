package br.com.alura.tarefa;

public class RealizaTarefa implements Runnable{

    @Override
    public void run() {
        System.out.println("Olá, mundo! ");
    }
}