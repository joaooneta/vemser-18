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
}
