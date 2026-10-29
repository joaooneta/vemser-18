package exercicio04;

public class ContaCorrente extends ContaBancaria{
    public ContaCorrente(String titular, int numeroDaConta, double saldo) {
        super(titular, numeroDaConta, saldo);
    }

    @Override
    public void sacar(double valor){
        if(valor <= 0){
            System.out.println("Valor de saque invalido");
        }else if(valor <= getSaldo()){
            super.sacar(valor);
        }else {
            double saldoComChequeEspecial = getSaldo() + 100.0;

            if (valor <= saldoComChequeEspecial) {
                System.out.println("Utilizando saldo com cheque especial");
                super.sacar(getSaldo());
            } else {
                System.out.println("Cheque Especial insuficiente");
            }
        }
    }
}
