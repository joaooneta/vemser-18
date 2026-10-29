package exercicio03;

public class Main {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Guerreiro", 50, 5);
        Mago mago = new Mago("Mago", 25, 5, 1);
        Arqueiro arqueiro = new Arqueiro("Arqueiro", 20, 5);

        guerreiro.atacar(1);
        guerreiro.receberDano(20);

        System.out.println("-----");

        mago.receberDano(15);
        mago.atacar(1);
        mago.atacar(1);

        System.out.println("-----");
        arqueiro.atacar(1);
        arqueiro.receberDano(25);
    }
}
