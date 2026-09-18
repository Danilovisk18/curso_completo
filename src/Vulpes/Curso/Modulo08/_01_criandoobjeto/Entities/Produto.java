package Vulpes.Curso.Modulo08._01_criandoobjeto.Entities;

public class Produto {
    public double pre;
    public int qtd;
    public String nome;

    public double valortotal(){
        return qtd * pre;
    }

    public void retirarproduto(int qtd){
        this.qtd -= qtd;
    }

    public void adicionarproduto(int qtd){
        this.qtd += qtd;
    }

    //Imprimindo com método print
    public void print(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço total: " + valortotal());
        System.out.print("Quantidade: " + qtd);
    }
    //Exemplo de uso:
    /*
    Produto produto = new Produto();
    Produto.print();
    */

    //Imprimindo com método toString
    public String toString(){
        return "\nNome: " + nome
        + "\nPreço unitário: " + String.format("%.2f",pre)
        + "\nPreço total: " + String.format("%.2f",valortotal())
        + "\nQuantidade: " + qtd;
    }
    /*Exemplo de uso
    Produto produto = new Produto();
    System.out.print(produto);
    */
}
