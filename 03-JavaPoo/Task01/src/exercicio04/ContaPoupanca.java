package exercicio04;

public class ContaPoupanca extends ContaBancaria{
    public ContaPoupanca(String titular, int numeroDaConta, double saldo) {
        super(titular, numeroDaConta, saldo);
    }

    public void renderRendimento(double taxa){
        if(taxa > 0){
            double rendimento = getSaldo() * (taxa / 100.0);
            System.out.println("Voce rendeu: R$ " + rendimento);
            depositar(rendimento);
        }else{
            System.out.println("Taxa de rendimento negativa");
        }
    }
}
