package Views;

import Controllers.RececionistaController;
import Models.Quarto;
import Models.Tipologia;
import Repositories.TipologiaRepository;

import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * View responsável pelo menu do Rececionista (GESTAO).
 * Este menu é acedido apenas após login com permissões de gestão.
 * Permite consultar quartos disponíveis e (futuramente) consultar reservas e efetuar novas reservas.
 */
public class RececaoView {

    /**
     * Controller responsável pelas funcionalidades do rececionista.
     */
    private RececionistaController rececionistaController;

    /**
     * Repository das tipologias, usado para obter descrição e preço de cada tipologia.
     */
    private TipologiaRepository tipologiaRepository;

    /**
     * Construtor do RececaoView.
     * Inicializa o controller e os repositórios necessários para realizar as consultas.
     *
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public RececaoView() throws FileNotFoundException {
        this.rececionistaController = new RececionistaController();
        this.tipologiaRepository = new TipologiaRepository();
    }

    /**
     * Apresenta o menu do rececionista e processa a opção escolhida pelo utilizador.
     *
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public void menu() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n\n***** MENU RECECIONISTA *****");
            System.out.println("1 - Consultar Quartos Disponíveis ");
            System.out.println("2 - Consultar Quartos Reservados");
            System.out.println("3 - Consultar Reservas Atuais ");
            System.out.println("4 - Efetuar uma Reserva");
            System.out.println("5 - Reservar uma Experiência");
            System.out.println("0 - Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {

                case 1:
                    consultarQuartosDisponiveis();
                    break;

                case 2:
                    // consultarQuartosReservados();
                    break;

                case 3:
                    // consultarReservasAtuaisSemanaAtual();
                    break;

                case 4:
                    // efetuarReserva();
                    break;

                case 5:
                    // reservarExperiencia();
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
     * Consulta e imprime os quartos disponíveis.
     * A lista de quartos disponíveis é obtida através do RececionistaController.
     * Para cada quarto, esta View encontra a sua tipologia para mostrar descrição e preço semanal.
     */
    private void consultarQuartosDisponiveis() {

        System.out.println("**** QUARTOS DISPONÍVEIS ****");

        for (Quarto quarto : rececionistaController.consultaQuartosDisponiveis()) {

            String descricao = "";
            double preco = 0;

            // Procura a tipologia correspondente ao quarto atual
            for (Tipologia tipologia : tipologiaRepository.getTipologiasArrayList()) {
                if (tipologia.getId() == quarto.getIdTipologia()) {
                    descricao = tipologia.getDescricao();
                    preco = tipologia.getPrecoSemana();
                }
            }

            System.out.printf("Quarto %d | %s | preço: %.2f%n", quarto.getNumQuarto(), descricao, preco);
        }
    }
}
