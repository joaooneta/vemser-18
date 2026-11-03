package exercicio02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerInputUsuario = new Scanner(System.in);
        Veiculo[] frota = new Veiculo[2];

        String marca;
        String modelo;
        int anoFabricacao;
        double precoBase;

        System.out.println("---------------------------");
        System.out.println(" --- Insira os Dados    ---");
        System.out.println("---------------------------");

        System.out.println("---------------------------");
        System.out.println(" --- Dados do Carro    --- ");
        System.out.println("---------------------------");
        System.out.println("Insira a Marca do Carro: ");
        marca = scannerInputUsuario.nextLine();

        System.out.println("Insira o Modelo do Carro: ");
        modelo = scannerInputUsuario.nextLine();

        System.out.println("Insira o ano de Fabricacao do Carro: ");
        anoFabricacao = scannerInputUsuario.nextInt();
        scannerInputUsuario.nextLine();

        System.out.println("Insira o Preco Base do Carro: ");
        precoBase = scannerInputUsuario.nextDouble();
        scannerInputUsuario.nextLine();

        System.out.println("Insira a Quantidade de Portas do Carro: ");
        int quantidadePortas = scannerInputUsuario.nextInt();
        scannerInputUsuario.nextLine();

        boolean temArCondicionado = false;
        boolean entradaValida = false;
        while(!entradaValida){
            System.out.println("Insira s(sim) ou n(nao) para a Presenca de Ar-Condicionado: ");
            String entradaTemArCondicionado = scannerInputUsuario.nextLine().trim().toLowerCase();

            if(entradaTemArCondicionado.equals("s")){
                temArCondicionado = true;
                entradaValida = true;
            }else if(entradaTemArCondicionado.equals("n")){
                temArCondicionado = false;
                entradaValida = true;
            }else{
                System.out.println("Entrada invalida!");
            }
        }

        frota[0] = new Carro(marca, modelo, anoFabricacao, precoBase, quantidadePortas, temArCondicionado);

        System.out.println("---------------------------");
        System.out.println(" --- Dados do Caminhao --- ");
        System.out.println("---------------------------");
        System.out.println("Insira a Marca do Caminhao: ");
        marca = scannerInputUsuario.nextLine();

        System.out.println("Insira o Modelo do Caminhao: ");
        modelo = scannerInputUsuario.nextLine();

        System.out.println("Insira o ano de Fabricacao do Caminhao: ");
        anoFabricacao = scannerInputUsuario.nextInt();
        scannerInputUsuario.nextLine();

        System.out.println("Insira o Preco Base do Caminhao: ");
        precoBase = scannerInputUsuario.nextDouble();
        scannerInputUsuario.nextLine();

        System.out.println("Insira a Capacidade de Cargas em Toneladas: ");
        double capacidadeCargaToneladas = scannerInputUsuario.nextDouble();
        scannerInputUsuario.nextLine();

        System.out.println("Insira a Quantidade de Eixos: ");
        int quantidadeEixos = scannerInputUsuario.nextInt();
        scannerInputUsuario.nextLine();

        frota[1] = new Caminhao(marca, modelo, anoFabricacao, precoBase, capacidadeCargaToneladas, quantidadeEixos);

        System.out.println("---------------------------");
        System.out.println(" --- Folha de Pagamento ---");
        System.out.println("---------------------------");

        for(int i = 0; i < frota.length; i++){
            frota[i].exibirDetalhes();

            if(i == 0){
                System.out.println("Imposto do Carro: R$" + String.format("%.2f", frota[i].calcularImposto()));
            }else{
                System.out.println("Imposto do Caminhao: R$" + String.format("%.2f", frota[i].calcularImposto()));
            }
        }

        scannerInputUsuario.close();
    }
}
