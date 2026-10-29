package exercicio02;

public class Caminhao extends Veiculo{
    private double capacidadeCargaToneladas;
    private int quantidadeEixos;

    public Caminhao(String marca, String modelo, int anoFabricacao, double precoBase, double capacidadeCargaToneladas, int quantidadeEixos) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override
    public double calcularImposto(){
        return (this.getPrecoBase() * 0.75) + (this.capacidadeCargaToneladas * 2.50) + (this.quantidadeEixos * 3.27);
    }

    public double getCapacidadeCargaToneladas() {
        return capacidadeCargaToneladas;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }
}
