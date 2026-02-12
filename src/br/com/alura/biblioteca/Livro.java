package br.com.alura.biblioteca;

import br.com.alura.banco.Cliente;

import java.time.LocalDate;

public class Livro {

    private String nome;
    private String autor;
    private LocalDate dataLancamento;
    private boolean reservado;

    public Livro(LocalDate dataLancamento, String autor, String nome) {
        this.dataLancamento = dataLancamento;
        this.autor = autor;
        this.nome = nome;
    }

    public void reservar(){
        this.reservado = true;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public boolean isReservado() {
        return reservado;
    }

    public void setReservado(boolean reservado) {
        this.reservado = reservado;
    }
}
