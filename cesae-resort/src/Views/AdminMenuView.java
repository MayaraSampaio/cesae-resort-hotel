package Views;

import Controllers.AdminController;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class AdminMenuView {
    private AdminController adminController;


    public AdminMenuView() throws FileNotFoundException {
        this.adminController = new AdminController();
    }

    public void menu() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n\n***** MENU ADMIN (ADMIN) *****");
            System.out.println("1. Consultar Total de Reservas");
            System.out.println("2. Consultar Total de Receitas");
            System.out.println("3. Consultar Reservas/Receitas Mensais");
            System.out.println("4. Consultar Tipologia de Quarto Mais Reservada");
            System.out.println("5. Consultar Experiência Mais Procurada - Adultos");
            System.out.println("6. Consultar Experiência Mais Procurada - Crianças");
            System.out.println("7. Consultar Experiência Mais Lucrativa");
            System.out.println("8. Consultar Experiência Menos Lucrativa");
            System.out.println("9. Consultar Quarto com Melhor Preço/Semana");
            System.out.println("10. Adicionar Novo Login");
            System.out.println("0. Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    // consultarTotalReservas();
                    break;

                case 2:
                    //consultarTotalReceitas();
                    break;

                case 3:
                    //consultarReceitasMensais();
                    break;

                case 4:
                    consultarTipologiaMaisReservada();
                    break;

                case 5:
                    // consultarExperienciaMaisProcuradaAdultos();
                    break;

                case 6:
                    //  consultarExperienciaMaisProcuradaCriancas();
                    break;

                case 7:
                    // consultarExperienciaMaisLucrativa();
                    break;

                case 8:
                    // consultarExperienciaMenosLucrativa();
                    break;

                case 9:
                    //consultarQuartoMelhorPrecoSemana();
                    break;

                case 10:
                    // adicionarNovoLogin();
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
    private void consultarTipologiaMaisReservada() throws FileNotFoundException {
        System.out.println("**** TIPOLOGIA DE QUARTO MAIS RESERVADA ****");
        System.out.println(adminController.consultarTipologiaQuartoMaisReservada());
    }
}
