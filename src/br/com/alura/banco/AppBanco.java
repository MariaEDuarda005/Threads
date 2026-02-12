package br.com.alura.banco;

import java.math.BigDecimal;

public class AppBanco {
    public static void main(String[] args) {
        var cliente = new Cliente("João");
        var conta = new Conta(cliente, new BigDecimal("150"));

        var operacao = new OperacaoSaque(conta, new BigDecimal("150"));

        // simular atividades paralelas
        Thread saqueJoao = new Thread(operacao); // cria na memoria - jvm
        Thread saqueMaria = new Thread(operacao);

        saqueMaria.start();
        saqueJoao.start();

        System.out.println(Thread.currentThread().getName());

        try {
            saqueJoao.join(); // esperar os metodos dos saques serem executados para so depois imprimir os dados
            saqueMaria.join();
        } catch (InterruptedException e) {
            throw new RuntimeException();
        }

        System.out.println("Saldo final: " + conta.getSaldo());

//        // Saque João
//        operacao.executa();
//        // Saque Maria
//        operacao.executa();
    }
}
