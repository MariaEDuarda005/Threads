package br.com.alura.biblioteca;

public class OperacaoReserva implements Runnable{

    private Livro livro;
    private Cliente cliente;

    public OperacaoReserva(Livro livro){
        System.out.println("Iniciando a reserva");
        if (!livro.isReservado()){
            livro.reservar();
            System.out.println("Reserva efetuada com sucesso! Aproveite a leitura, "
                    + Thread.currentThread().getName());
        } else {
            System.out.println("O livro já foi reservado, "
                    + Thread.currentThread().getName());
        }
    }

    @Override
    public void run() {

    }
}
