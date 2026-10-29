package exercicio06;

public class Ingresso {
    private String nomeEvento;
    private double precoBase;

    public Ingresso(String nomeEvento, double precoBase) {
        this.nomeEvento = nomeEvento;
        this.precoBase = precoBase;
    }

    public double calcularPrecoFinal(){
        return precoBase;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void exibirDetalhes(){
        System.out.println("Nome Evento: " + nomeEvento);
        System.out.println("Preco Base: R$ " + precoBase);
    }
}
