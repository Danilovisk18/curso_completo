package Vulpes.Livro.lacos.exercicio09;

public class Main {
    public static void main(String[] args) {

        double fah,cel;

        System.out.println("-celsius-".toUpperCase());
        for(int i = 10; i <= 100; i += 10){
            cel = (double)((i * 9/5) + 35);
            System.out.printf("%.2f%n",cel);
        }

        System.out.println("-fahrenheit-".toUpperCase());
        for(int i = 10; i <= 100; i += 10){
            fah = (double)(i - 32) * 5/9;
            System.out.printf("%.2f%n",fah);
        }
    }
}
