package Vulpes.Livro.lacos.exercicio04;

public class Main {
    public static void main(String[] args){
        int intermediario = 0;
        for(int i = 1; i <= 500; i++){
            if(i%2 == 0){
            intermediario += i;
            }
        }

        System.out.print(intermediario);
    }
}
