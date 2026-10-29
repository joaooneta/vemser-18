package exercicio05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerInputUsuario = new Scanner(System.in);
        Imovel[] portfolio = new Imovel[2];

        String endereco;
        double areaTotal;
        double valorBaseAluguel;

        System.out.println("--- Cadastrando dados ---");

        for(int i = 0; i < 2; i++){
            String imovel = i == 0 ? "Apartamento" : "Casa";
            System.out.println("Preenchendo dados do(a) " + imovel);

            System.out.println("Endereco: ");
            endereco = scannerInputUsuario.nextLine();

            System.out.println("Area Total: ");
            areaTotal = scannerInputUsuario.nextDouble();
            scannerInputUsuario.nextLine();

            System.out.println("Valor Base Aluguel: ");
            valorBaseAluguel = scannerInputUsuario.nextDouble();
            scannerInputUsuario.nextLine();

            if(i == 0){
                System.out.println("Numero Andar: ");
                int numeroAndar = scannerInputUsuario.nextInt();
                scannerInputUsuario.nextLine();

                System.out.println("Valor condominio: ");
                double valorCondominio = scannerInputUsuario.nextDouble();
                scannerInputUsuario.nextLine();

                portfolio[i] = new Apartamento(endereco, areaTotal, valorBaseAluguel, numeroAndar, valorCondominio);
            }else{
                System.out.println("Tamanho Quintal: ");
                double tamanhoQuintal = scannerInputUsuario.nextDouble();
                scannerInputUsuario.nextLine();

                System.out.println("Possui piscina: ");
                boolean possuiPiscina = scannerInputUsuario.nextBoolean();
                scannerInputUsuario.nextLine();

                portfolio[i] = new Casa(endereco, areaTotal, valorBaseAluguel, tamanhoQuintal, possuiPiscina);
            }
        }

        System.out.println(" ----- ");

        System.out.println("--- Exibindo dados ---");

        for(int i = 0; i < 2; i++){
            String imovel = i == 0 ? "Apartamento" : "Casa";
            System.out.println("Dados da(o) " + imovel);

            portfolio[i].exibirDados();
            System.out.println(" ----- ");
        }
    }
}
