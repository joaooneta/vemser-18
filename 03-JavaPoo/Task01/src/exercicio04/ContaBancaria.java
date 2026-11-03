package exercicio04;

public class ContaBancaria {
    private String titular;
    private int numeroDaConta;
    protected double saldo;

    public ContaBancaria(String titular, int numeroDaConta, double saldo) {
        this.titular = titular;
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo = saldo + valor;
            System.out.println(titular + ", Voce deposito: R$ " + valor + ", saldo: R$ " + saldo);
        }else{
            System.out.println("Valor de deposito invalido");
        }
    }

    public void sacar(double valor){
        if(valor > 0 && valor <= saldo){
            saldo = saldo - valor;
            System.out.println(titular + ", voce conseguiu sacar, saldo: R$" + saldo);
        }else{
            System.out.println("Saldo insuficiente: R$ " + saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }
}
