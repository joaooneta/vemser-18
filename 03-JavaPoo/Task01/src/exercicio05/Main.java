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

                boolean possuiPiscina = false;
                boolean entradaValida = false;
                while(!entradaValida){
                    System.out.println("Insira s(sim) ou n(nao) para a presenca de piscina: ");
                    String entradaTemPiscina = scannerInputUsuario.nextLine().trim().toLowerCase();

                    if(entradaTemPiscina.equals("s")){
                        possuiPiscina = true;
                        entradaValida = true;
                    }else if(entradaTemPiscina.equals("n")){
                        possuiPiscina = false;
                        entradaValida = true;
                    }else{
                        System.out.println("Entrada invalida!");
                    }
                }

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

        scannerInputUsuario.close();
    }
}
