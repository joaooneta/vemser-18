package exercicio04;

public class Main {
    public static void main(String[] args) {
        ContaCorrente contaCorrente = new ContaCorrente("Conta Corrente", 1, 100, 100);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Conta Poupanca", 2, 100);

        contaCorrente.sacar(50);
        contaCorrente.sacar(100);
        contaCorrente.sacar(150);

        System.out.println("-----");

        contaPoupanca.sacar(100);
        contaPoupanca.sacar(50);
        contaPoupanca.depositar(10);
        contaPoupanca.renderRendimento(10);
    }
}
