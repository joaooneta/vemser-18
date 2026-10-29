package exercicio06;

public class IngressoMeia extends Ingresso{
    private String documentoComprobatorio;
    private double percentualDesconto;

    public IngressoMeia(String nomeEvento, double precoBase, String documentoComprobatorio, double percentualDesconto) {
        super(nomeEvento, precoBase);
        this.documentoComprobatorio = documentoComprobatorio;
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double calcularPrecoFinal(){
        return getPrecoBase() - (getPrecoBase() * percentualDesconto);
    }

    public String getDocumentoComprobatorio() {
        return documentoComprobatorio;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    @Override
    public void exibirDetalhes(){
        super.exibirDetalhes();
        System.out.println("Documento Comprobatorio: " + documentoComprobatorio);
        System.out.println("Percentual Desconto: " + percentualDesconto * 100 + " %");
        System.out.println("Preco Final: R$ " + calcularPrecoFinal());
    }
}
