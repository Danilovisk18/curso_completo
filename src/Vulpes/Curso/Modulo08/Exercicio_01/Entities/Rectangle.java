package Vulpes.Curso.Modulo08.Exercicio_01.Entities;

public class Rectangle {
    public double altura;
    public double largura;

    public double Area(){
        return altura * largura;
    }

    public double perimeter(){
        return 2 * (altura + largura);
    }

    public double diagonal(){
        double d = 0.0;
        double a = Math.pow(altura, 2);
        double b = Math.pow(largura, 2);
        d = Math.sqrt(a + b);
        return d;
    }

    public String toString(){
        return "\nArea: ".toUpperCase() + Area()
        + "\nPerímetro: ".toUpperCase() + perimeter()
        + "\nDiagonal: ".toUpperCase() + diagonal();
    }
}
