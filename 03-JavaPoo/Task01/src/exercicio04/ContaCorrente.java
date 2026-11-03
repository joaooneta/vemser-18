package exercicio04;

public class ContaCorrente extends ContaBancaria{
    private double tetoDoChequeEspecial;

    public ContaCorrente(String titular, int numeroDaConta, double saldo, double tetoDoChequeEspecial) {
        super(titular, numeroDaConta, saldo);
        this.tetoDoChequeEspecial = tetoDoChequeEspecial;
    }

    @Override
    public void sacar(double valor){
        if(valor <= 0){
            System.out.println("Valor de saque invalido");
        }else if(valor <= getSaldo()){
            super.sacar(valor);
        }else {
            double saldoComChequeEspecial = getSaldo() + tetoDoChequeEspecial;

            if (valor <= saldoComChequeEspecial) {
                System.out.println("Utilizando saldo com cheque especial");
                this.saldo = this.saldo - valor;
                System.out.println(getTitular() + ", voce conseguiu sacar, saldo: R$" + saldo);
            } else {
                System.out.println("Cheque Especial insuficiente");
            }
        }
    }
}
