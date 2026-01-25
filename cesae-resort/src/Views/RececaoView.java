package Views;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class RececaoView {

    public void menu() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n\n***** MENU RECECIONISTA *****");
            System.out.println("1. Consultar Quartos Disponíveis ");
            System.out.println("2. Consultar Quartos Reservados");
            System.out.println("3. Consultar Reservas Atuais ");
            System.out.println("4. Efetuar uma Reserva");
            System.out.println("5. Reservar uma Experiência");
            System.out.println("0. Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    //consultarQuartosDisponiveisSemanaAtual();
                    break;

                case 2:
                    //consultarQuartosReservados();
                    break;

                case 3:
                    //consultarReservasAtuaisSemanaAtual();
                    break;

                case 4:
                    //efetuarReserva();
                    break;

                case 5:
                   // reservarExperiencia();
                    break;

                case 0:
                    System.out.println("A voltar ⍈");
                    break;

                default:
                    System.out.println("Opção Inválida: " + opcao );
                    break;
            }

        } while (opcao != 0);
    }
}
