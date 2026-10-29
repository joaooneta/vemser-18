package exercicio01;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Geladeira", 2000.00);
        ProdutoFisico produtoFisico1 = new ProdutoFisico("Armario", 950.30, 200.35, 20.00);
        ProdutoDigital produtoDigital1 = new ProdutoDigital("Ebook", 50.20, 1.5, 20.32);
        ProdutoPromocional produtoPromocional1 = new ProdutoPromocional("Carro", 16320.30, 0.20);

        System.out.println(" --- Produto ---");
        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preco Base: R$ " + produto1.getPrecoBase());
        System.out.println(" --------------- ");

        System.out.println(" --- Produto Fisico ---");
        System.out.println("Nome: " + produtoFisico1.getNome());
        System.out.println("Preco Base: R$ " + produtoFisico1.getPrecoBase());
        System.out.println("Peso: " + produtoFisico1.getPeso() + " KG");
        System.out.println("Taxa Frete: R$ " + produtoFisico1.getTaxaFrete());
        System.out.println("Preco Final: R$ " + produtoFisico1.calcularPrecoFinal());
        System.out.println(" --------------- ");

        System.out.println(" --- Produto Digital ---");
        System.out.println("Nome: " + produtoDigital1.getNome());
        System.out.println("Preco Base: R$ " + produtoDigital1.getPrecoBase());
        System.out.println("Tamanho do Arquivo: " + produtoDigital1.getTamanhoArquivoMB() + " MB");
        System.out.println("Taxa de Armazenamento: R$ " + produtoDigital1.getTaxaDeArmazenamento() + " Por MB");
        System.out.println("Preco Final: R$ " + produtoDigital1.calcularPrecoFinal());
        System.out.println(" --------------- ");

        System.out.println(" --- Produto Promocional ---");
        System.out.println("Nome: " + produtoPromocional1.getNome());
        System.out.println("Preco Base: R$ " + produtoPromocional1.getPrecoBase());
        System.out.println("Percentual fixo de Desconto: " + produtoPromocional1.getDescontoFixo() * 100 + "%");
        System.out.println("Preco Final: R$ " + produtoPromocional1.calcularPrecoFinal());
        System.out.println(" --------------- ");
    }
}
