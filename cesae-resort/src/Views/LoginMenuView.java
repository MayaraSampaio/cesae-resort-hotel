package Views;

import Controllers.LoginController;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LoginMenuView {

    private LoginController loginController;

    public LoginMenuView() throws FileNotFoundException {
        this.loginController = new LoginController();
    }


    public void menu() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n\n***** CESAE RESORT *****");
            System.out.println("1. Cliente ");
            System.out.println("2. Login : ADMIN ");
            System.out.println("3. Login : GESTAO ");
            System.out.println("4. Login : GUIA ");

            System.out.println("0. Sair");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1: // Cliente
                    ClienteView cv = new ClienteView();
                    cv.menu();
                    break;

                case 2: // Login ADMIN
                    //menuLogin();
                    break;

                case 3: // Login GESTAO
                    //menuLogin();
                    break;

                case 4: // Login GUIA
                    //menuLogin();
                    break;


                case 0: // Sair
                    System.out.println("A encerrar ⍈");
                    break;

                default:
                    System.out.println("Opção Inválida: " + opcao);
                    break;
            }
        } while (opcao != 0);
    }
}
