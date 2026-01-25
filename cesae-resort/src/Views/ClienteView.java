package Views;

import Controllers.ClienteController;

import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * View responsável pelo menu do Cliente.
 * Este menu é público, ou seja, pode ser acedido sem login.
 * Permite ao utilizador consultar informações sobre quartos e experiências.
 */
public class ClienteView {

    /**
     * Controller associado à View do Cliente.
     * Contém a lógica de negócio para as funcionalidades do menu.
     */
    private ClienteController clienteController;

    /**
     * Construtor do ClienteView.
     * Inicializa o ClienteController necessário para executar as consultas.
     *
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public ClienteView() throws FileNotFoundException {
        this.clienteController = new ClienteController();
    }

    /**
     * Apresenta o menu do Cliente e processa a opção escolhida pelo utilizador.
     *
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public void menu() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n\n***** MENU CLIENTE *****");
            System.out.println("1- Consultar Quartos Disponíveis");
            System.out.println("2- Consultar Experiências Disponíveis");
            System.out.println("3- Consultar Experiência Favorita");
            System.out.println("4- Consultar Experiência Top-Seller");
            System.out.println("5- Avaliar uma Experiência");
            System.out.println("0- Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {

                case 1:
                    // consultarQuartosDisponiveis();
                    break;

                case 2:
                    // consultarExperienciasDisponiveis();
                    break;

                case 3:
                    // consultarExperienciaFavorita();
                    break;

                case 4:
                    consultarExperienciaTopSeller();
                    break;

                case 5:
                    // avaliarExperiencia();
                    break;

                case 0:
                    System.out.println("A voltar ⍈");
                    break;

                default:
                    System.out.println("Opção Inválida: " + opcao);
                    break;
            }

        } while (opcao != 0);
    }

    /**
     * Consulta e imprime a experiência Top-Seller (mais vendida).
     * A lógica para determinar a experiência mais vendida encontra-se no ClienteController.
     */
    private void consultarExperienciaTopSeller() {

        System.out.println("\n*** TOP SELLER ***");
        System.out.println(this.clienteController.consultaExperienciaMaisVendida());
    }
}
