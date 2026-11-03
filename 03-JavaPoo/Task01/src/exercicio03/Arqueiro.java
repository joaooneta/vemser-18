package exercicio03;

import java.util.Random;

public class Arqueiro extends Personagem{
    public Arqueiro(String nome, int vida, int nivel) {
        super(nome, vida, nivel);
    }

    @Override
    public void atacar(Personagem alvo, int dano){
        Random random = new Random();

        int chanceCritico = random.nextInt(100);

        boolean foiCritico = chanceCritico < 90;

        if(foiCritico){
            int danoCritico = dano + (3 * getNivel());
            System.out.println("Dano critico! o " + this.getNome() +  " casou " + danoCritico + " de dano ao alvo: " + alvo.getNome());
            alvo.receberDano(danoCritico);
        }else{
            super.atacar(alvo, dano);
        }
    }
}
