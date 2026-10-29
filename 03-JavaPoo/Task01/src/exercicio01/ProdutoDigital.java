package exercicio01;

public class ProdutoDigital extends Produto{
    private double tamanhoArquivoMB;
    private double taxaDeArmazenamento;

    public ProdutoDigital(String nome, double precoBase, double tamanhoArquivoMB, double taxaDeArmazenamento) {
        super(nome, precoBase);
        this.tamanhoArquivoMB = tamanhoArquivoMB;
        this.taxaDeArmazenamento = taxaDeArmazenamento;
    }

    @Override
    public double calcularPrecoFinal(){
        return this.getPrecoBase() + (this.tamanhoArquivoMB * this.taxaDeArmazenamento);
    }

    public double getTamanhoArquivoMB() {
        return tamanhoArquivoMB;
    }

    public double getTaxaDeArmazenamento() {
        return taxaDeArmazenamento;
    }
}
