package exercicio05;

public class Casa extends Imovel{
    private double tamanhoQuintal;
    private boolean possuiPiscina;

    public Casa(String endereco, double areaTotal, double valorBaseAluguel, double tamanhoQuintal, boolean possuiPiscina) {
        super(endereco, areaTotal, valorBaseAluguel);
        this.tamanhoQuintal = tamanhoQuintal;
        this.possuiPiscina = possuiPiscina;
    }

    @Override
    public double calcularValorTotalLocacao(){
        double taxaAdicional = possuiPiscina ? 100.0 : 0.0;
        return getValorBaseAluguel() + taxaAdicional;
    }

    public double getTamanhoQuintal() {
        return tamanhoQuintal;
    }

    public boolean isPossuiPiscina() {
        return possuiPiscina;
    }

    @Override
    public void exibirDados(){
        super.exibirDados();
        String textoExibirPossuiPiscina = possuiPiscina ? "Sim" : "Nao";
        System.out.println("Tamanho Quintal: " + tamanhoQuintal);
        System.out.println("Possui Piscina: " + textoExibirPossuiPiscina);
        System.out.println("Valor Total Locacao: " + calcularValorTotalLocacao());
    }
}
