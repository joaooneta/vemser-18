package exercicio03;

public class Mago extends Personagem{
    private int mana;

    public Mago(String nome, int vida, int nivel, int mana) {
        super(nome, vida, nivel);
        this.mana = mana;
    }

    @Override
    public void atacar(Personagem alvo, int dano){
        int custoMana = 1;

        if(custoMana > mana){
            System.out.println(getNome() + " nao tem mana suficiente para atacar com magia");
            super.atacar(alvo, dano);
        }else{
            mana = mana - custoMana;
            int danoEspecial = dano + (2 * getNivel());
            System.out.println(getNome() + " causou " + danoEspecial + " de dano magico ao alvo: " + alvo.getNome());
            System.out.println("Mana restante: " + mana);
            alvo.receberDano(dano);
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
