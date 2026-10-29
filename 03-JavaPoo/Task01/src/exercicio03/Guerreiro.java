package exercicio03;

public class Guerreiro extends Personagem{
    public Guerreiro(String nome, int vida, int nivel) {
        super(nome, vida, nivel);
    }

    @Override
    public void receberDano(int dano){
        int danoAbsorvido = getNivel() * 1;

        System.out.println("O " + getNome() + " absorveu " + danoAbsorvido + " de dano");

        int danoTotal = dano - danoAbsorvido;

        if(danoTotal < 0){
            danoTotal = 0;
        }

        super.receberDano(danoTotal);
    }
}
