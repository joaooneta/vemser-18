package exercicio01;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Geladeira", 2000.00);
        ProdutoFisico produtoFisico1 = new ProdutoFisico("Armario", 950.30, 200.35, 20.00);
        ProdutoDigital produtoDigital1 = new ProdutoDigital("Ebook", 50.20, 1.5, 20.32);
        ProdutoPromocional produtoPromocional1 = new ProdutoPromocional("Carro", 16320.30, 0.20);

        produto1.exibirDetalhes();

        produtoFisico1.exibirDetalhes();

        produtoDigital1.exibirDetalhes();

        produtoPromocional1.exibirDetalhes();
    }
}
