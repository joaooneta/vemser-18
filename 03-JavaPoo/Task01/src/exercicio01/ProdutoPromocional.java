package exercicio01;

public class ProdutoPromocional extends Produto{
    private double descontoFixo;

    public ProdutoPromocional(String nome, double precoBase, double descontoFixo) {
        super(nome, precoBase);
        this.descontoFixo = descontoFixo;
    }

    @Override
    public double calcularPrecoFinal(){
        return this.getPrecoBase() - (this.getPrecoBase() * this.descontoFixo);
    }

    public double getDescontoFixo() {
        return this.descontoFixo;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println(" --- Produto Promocional ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Preco Base: R$ " + getPrecoBase());
        System.out.println("Percentual fixo de Desconto: " + getDescontoFixo() * 100 + "%");
        System.out.println("Preco Final: R$ " + calcularPrecoFinal());
        System.out.println(" --------------- ");
    }
}
