package exercicio02;

public class Carro extends Veiculo{
    private int quantidadePortas;
    private boolean temArCondicionado;

    public Carro(String marca, String modelo, int anoFabricacao, double precoBase, int quantidadePortas, boolean temArCondicionado) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.quantidadePortas = quantidadePortas;
        this.temArCondicionado = temArCondicionado;
    }

    @Override
    public double calcularImposto(){
        double taxaArCondicionado = this.temArCondicionado ? 20.30 : 0.0;
        return (this.getPrecoBase() * 0.5) + (this.quantidadePortas * 0.2) + taxaArCondicionado;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public boolean isTemArCondicionado() {
        return temArCondicionado;
    }
}
