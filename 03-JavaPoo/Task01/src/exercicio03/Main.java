package exercicio03;

public class Main {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Guerreiro", 50, 5);
        Mago mago = new Mago("Mago", 25, 5, 1);
        Arqueiro arqueiro = new Arqueiro("Arqueiro", 1, 5);

        mago.atacar(guerreiro, 1);

        System.out.println("-----");

        arqueiro.atacar(guerreiro, 1);

        System.out.println("-----");

        guerreiro.atacar(arqueiro,1);
    }
}
