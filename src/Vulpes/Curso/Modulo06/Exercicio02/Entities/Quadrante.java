package Vulpes.Curso.Modulo06.Exercicio02.Entities;

public class Quadrante {
    public static void VerificarQuadrante(int x, int y){
        if(x > 0 && y > 0){
            System.out.println("Quadrante 1.");
        }else if(x < 0 && y > 0){
            System.out.println("Quadrante 2.");
        }else if(x < 0 && y < 0){
            System.out.println("Quadrante 3.");
        }else if(x > 0 && y < 0){
            System.out.println("Quadrante 4.");
        }
    }
}
