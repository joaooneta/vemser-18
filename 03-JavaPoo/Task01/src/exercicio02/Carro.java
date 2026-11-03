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

    @Override
    public void exibirDetalhes(){
        System.out.println(" --- Carro ---");
        System.out.println("Marca: " + this.getMarca());
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Ano: " + this.getAnoFabricacao());
        System.out.println("Preco Base: R$ " + this.getPrecoBase());
        System.out.println("Quantidade de Portas: " + quantidadePortas);
        System.out.println("Tem Ar Condicionado: " + (temArCondicionado ? "Sim" : "Nao"));
        System.out.println(" --------------- ");
    }
}
