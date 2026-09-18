package Vulpes.Curso.Modulo09._02_encapsulamento.Entities;

public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(){
    }

    public Product(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public Product(String name, double price){
        this.name = name;
        this.price = price;
        //Opcional
        //quantity = 0;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public int getQuantity(){
        return quantity;
    }

    public double totalValue(){
        return quantity * price;
    }

    public void addProduct(int quantity){
        this.quantity += quantity;
    }

    public void removeProduct(int quantity){
        this.quantity -= quantity;
    }

    public String toString(){
        return name
        + ", price R$"
        + String.format("%.2f",price)
        + ", quantity in stock "
        + quantity
        + ", total value R$"
        + String.format("%.2f",totalValue());
    }
}
