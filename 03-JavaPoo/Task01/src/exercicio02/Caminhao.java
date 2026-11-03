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

    @Override
    public void exibirDetalhes(){
        System.out.println(" --- Carro ---");
        System.out.println("Marca: " + this.getMarca());
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Ano: " + this.getAnoFabricacao());
        System.out.println("Preco Base: R$ " + this.getPrecoBase());
        System.out.println("Capacidade de Carga: " + capacidadeCargaToneladas + " TON");
        System.out.println("Quantidade de eixos: " + quantidadeEixos + " eixos");
        System.out.println(" --------------- ");
    }
}
