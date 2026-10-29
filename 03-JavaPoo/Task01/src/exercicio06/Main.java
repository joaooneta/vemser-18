package exercicio06;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerInputUsuario = new Scanner(System.in);
        ArrayList<Ingresso> ingressos = new ArrayList<>();
        boolean continuar = true;

        while(continuar){
            System.out.println("Deseja Cadastrar um Ingresso(true/false): ");
            continuar = scannerInputUsuario.nextBoolean();
            scannerInputUsuario.nextLine();

            if(continuar == false){
                break;
            }

            System.out.println(" --- Cadastrando Ingressos ---");
            System.out.println(" 1: Cadastrar Ingresso VIP");
            System.out.println(" 2: Cadastrar Meia Entrada");
            System.out.println(" ---------------------------- ");

            int opcao = scannerInputUsuario.nextInt();
            scannerInputUsuario.nextLine();

            String cadastroOpcaoTexto = opcao == 1 ? "Ingresso Vip" : "Meia Entrada";

            System.out.println(" --- Cadastrando " + cadastroOpcaoTexto + " --- ");

            System.out.println("Nome Evento: ");
            String nomeEvento = scannerInputUsuario.nextLine();

            System.out.println("Preco Base: ");
            double precoBase = scannerInputUsuario.nextDouble();
            scannerInputUsuario.nextLine();

            if(opcao == 1){
                System.out.println("Valor Camarote");
                double valorCamarote = scannerInputUsuario.nextDouble();
                scannerInputUsuario.nextLine();

                System.out.println("Tem open bar (true/false): ");
                boolean temOpenBar = scannerInputUsuario.nextBoolean();
                scannerInputUsuario.nextLine();

                ingressos.add(new IngressoVIP(nomeEvento, precoBase, valorCamarote, temOpenBar));

                System.out.println("Ingresso VIP cadastrado");
            }else if(opcao == 2){
                System.out.println("Documento Comprobatorio: ");
                String documentoComprobatorio = scannerInputUsuario.nextLine();

                System.out.println("Desconto: ");
                double percentualDesconto = scannerInputUsuario.nextDouble();
                scannerInputUsuario.nextLine();

                ingressos.add(new IngressoMeia(nomeEvento, precoBase, documentoComprobatorio, percentualDesconto));

                System.out.println("Meia entrada cadastrada");
            }else{
                System.out.println("Opcao invalida");
            }
        }

        System.out.println(" ----- ");

        if(ingressos.size() == 0){
            System.out.println("Nenhum ingresso cadastrado");
        }else{
            for (Ingresso ingresso: ingressos){
                ingresso.exibirDetalhes();

                System.out.println(" ----- ");
            }
        }
    }
}
