package exercicio05;

public class Imovel {
    private String endereco;
    private double areaTotal;
    private double valorBaseAluguel;

    public Imovel(String endereco, double areaTotal, double valorBaseAluguel) {
        this.endereco = endereco;
        this.areaTotal = areaTotal;
        this.valorBaseAluguel = valorBaseAluguel;
    }

    public double calcularValorTotalLocacao(){
        return valorBaseAluguel;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public double getValorBaseAluguel() {
        return valorBaseAluguel;
    }

    public void exibirDados(){
        System.out.println("Endereco: " + endereco);
        System.out.println("Area Total: " + areaTotal);
        System.out.println("Valor Base Aluguel: " + valorBaseAluguel);
    }
}
