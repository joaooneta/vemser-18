package exercicio03;

public class Personagem {
    private String nome;
    private int vida;
    private int nivel;

    public Personagem(String nome, int vida, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = nivel;
    }

    public void receberDano(int dano){
        if(vida - dano < 0){
            vida = 0;
            System.out.println("O " + nome + " morreu, vida: " + vida);
        }else{
            vida = vida - dano;
            System.out.println("O " + nome + " sofreu dano, vida: " + vida);
        }
    }

    public void atacar(Personagem alvo, int dano){
        int danoTotal = dano * nivel;
        System.out.println("O " + nome + " causou " + danoTotal + " de dano ao alvo: " + alvo.getNome());

        alvo.receberDano(danoTotal);
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }
}
