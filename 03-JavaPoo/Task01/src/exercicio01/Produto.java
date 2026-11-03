package exercicio01;

public class Produto {
    private String nome;
    private double precoBase;

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }


    public double getPrecoBase() {
        return precoBase;
    }

    public double calcularPrecoFinal(){
        return this.precoBase;
    }

    public void exibirDetalhes(){
        System.out.println(" --- Produto ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Preco Base: R$ " + getPrecoBase());
        System.out.println(" --------------- ");
    }
}
