package exercicio06;

public class IngressoVIP extends Ingresso{
    private double valorCamarote;
    private boolean temOpenBar;

    public IngressoVIP(String nomeEvento, double precoBase, double valorCamarote, boolean temOpenBar) {
        super(nomeEvento, precoBase);
        this.valorCamarote = valorCamarote;
        this.temOpenBar = temOpenBar;
    }

    @Override
    public double calcularPrecoFinal(){
        double taxaOpenBar = temOpenBar ? 100.0 : 0;
        return getPrecoBase() + valorCamarote + taxaOpenBar;
    }

    public double getValorCamarote() {
        return valorCamarote;
    }

    public boolean isTemOpenBar() {
        return temOpenBar;
    }

    @Override
    public void exibirDetalhes(){
        super.exibirDetalhes();
        String textoTemOpenBar = temOpenBar ? "Sim" : "Nao";

        System.out.println("Valor Camarote: " + valorCamarote);
        System.out.println("Tem Open Bar: " + textoTemOpenBar);
        System.out.println("Preco Final: R$ " + calcularPrecoFinal());
    }
}
