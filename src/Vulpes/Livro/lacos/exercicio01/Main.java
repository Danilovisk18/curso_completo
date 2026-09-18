package Vulpes.Livro.lacos.exercicio01;

public class Main {
    public static void main(String[] args){
        double x;
        for(int i = 15; i <= 200; i++){
            x = i;
            x = Math.pow(x, 2);
            System.out.print((int) x + "\n");
        }
    }
}
