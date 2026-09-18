package Vulpes.Curso.Modulo05.Exercicio05.Menu;

public class Comidas {
    public static double CachorroQuente(int quantidade){
        double preco = quantidade * 4.0;
        return preco;
    }

    public static double Xsalada(int quantidade){
        double preco = quantidade * 4.50;
        return preco;
    }

    public static double Xbacon(int quantidade){
        double preco = quantidade * 5.0;
        return preco;
    }

    public static double torrada(int quantidade){
        double preco = quantidade * 2.0;
        return preco;
    }

    public static double refri(int quantidade){
        double preco = quantidade * 1.50;
        return preco;
    }
}
