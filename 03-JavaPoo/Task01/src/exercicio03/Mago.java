package exercicio03;

public class Mago extends Personagem{
    private int mana;

    public Mago(String nome, int vida, int nivel, int mana) {
        super(nome, vida, nivel);
        this.mana = mana;
    }

    public int atacar(int dano){
        int custoMana = 1;

        if(custoMana > mana){
            System.out.println(getNome() + " nao tem mana suficiente para atacar com magia");
            return super.atacar(dano);
        }else{
            mana = mana - custoMana;
            int danoEspecial = dano + (2 * getNivel());
            System.out.println(getNome() + " causou " + danoEspecial + " de dano magico");
            System.out.println("Mana restante: " + mana);
            return danoEspecial;
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
