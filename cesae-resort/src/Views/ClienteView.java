package Views;

import Controllers.ClienteController;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class ClienteView {
    private ClienteController clienteController;

    public ClienteView() throws FileNotFoundException {
        this.clienteController = new ClienteController();
    }

    public void menu() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n\n***** MENU CLIENTE *****");
            System.out.println("1. Consultar Quartos Disponíveis");
            System.out.println("2. Consultar Experiências Disponíveis");
            System.out.println("3. Consultar Experiência Favorita");
            System.out.println("4. Consultar Experiência Top-Seller");
            System.out.println("5. Avaliar uma Experiência");
            System.out.println("0. Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    //consultarQuartosDisponiveis();
                    break;

                case 2:
                    //consultarExperienciasDisponiveis();
                    break;

                case 3:
                    //consultarExperienciaFavorita();
                    break;

                case 4:
                    consultarExperienciaTopSeller();
                    break;

                case 5:
                    //avaliarExperiencia();
                    break;

                case 0:
                    System.out.println("A voltar ⍈");
                    break;

                default:
                    System.out.println(" Opção Inválida: " + opcao );
                    break;
            }

        } while (opcao != 0);
    }

    private void consultarExperienciaTopSeller() {
        System.out.println("\n*** TOP SELLER ***");
        System.out.println(this.clienteController.consultaExperienciaMaisVendida());

    }
}
