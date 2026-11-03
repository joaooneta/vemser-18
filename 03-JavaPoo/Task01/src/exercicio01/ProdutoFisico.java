package exercicio01;

public class ProdutoFisico extends Produto{
    private double peso;
    private double taxaFrete;

    public ProdutoFisico(String nome, double precoBase, double peso, double taxaFrete) {
        super(nome, precoBase);
        this.peso = peso;
        this.taxaFrete = taxaFrete;
    }

    @Override
    public double calcularPrecoFinal(){
        return this.getPrecoBase() + (this.peso * this.taxaFrete);
    }

    public double getPeso() {
        return peso;
    }

    public double getTaxaFrete() {
        return taxaFrete;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println(" --- Produto Fisico ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Preco Base: R$ " + getPrecoBase());
        System.out.println("Peso: " + getPeso() + " KG");
        System.out.println("Taxa Frete: R$ " + getTaxaFrete());
        System.out.println("Preco Final: R$ " + calcularPrecoFinal());
        System.out.println(" --------------- ");
    }
}
