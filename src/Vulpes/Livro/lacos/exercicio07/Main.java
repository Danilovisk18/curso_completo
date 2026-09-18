package Vulpes.Livro.lacos.exercicio07;

public class Main {
    public static void main(String[] args) {
        double x = 3.0; double y;

        for(int i = 0; i <= 15; i++){
            y = Math.pow((int)x, (int)i);
            System.out.println((int)y);
        }
    }
}
