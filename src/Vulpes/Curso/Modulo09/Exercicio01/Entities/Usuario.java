package Vulpes.Curso.Modulo09.Exercicio01.Entities;

public class Usuario {
    public final double taxaBanco = 5.00;
    private String nome;
    private int id;
    private double saldo;

    public Usuario(){
    }

    public Usuario(String nome, int id, double depositoInicial){
        this.nome = nome;
        this.id = id;
        depositar(depositoInicial);
    }

    public Usuario(String nome, int id){
        this.nome = nome;
        this.id = id;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getId(){
        return id;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        saldo -= valor + taxaBanco;
    }

    public String toString(){
        return "Conta "
        + id
        + ", Nome: "
        + nome
        + ", Saldo: $ "
        + String.format("%.2f", saldo);
    }

}
