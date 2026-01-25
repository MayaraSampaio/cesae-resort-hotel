package Views;
import Controllers.LoginController;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * View responsável pelo menu inicial da aplicação CESAE Resort.
 * Permite acesso ao menu público do Cliente e ao menu de Login para utilizadores internos
 * (ADMIN, GESTAO e GUIA).
 */
public class LoginMenuView {

    /**
     * Controller responsável pela validação das credenciais de login.
     */
    private LoginController loginController;

    /**
     * Construtor do LoginMenuView.
     * Inicializa o LoginController.
     *
     * @throws FileNotFoundException caso o ficheiro de logins não seja encontrado
     */
    public LoginMenuView() throws FileNotFoundException {
        this.loginController = new LoginController();
    }

    /**
     * Mostra o menu principal da aplicação e executa a opção escolhida pelo utilizador.
     *
     * Opções disponíveis:
     * 1 - Menu Cliente (público)
     * 2 - Login (ADMIN | GESTAO | GUIA)
     * 0 - Sair
     *
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public void menu() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n\n***** CESAE RESORT *****");
            System.out.println("1- Cliente ");
            System.out.println("2- Login (ADMIN | GESTAO | GUIA)");
            System.out.println("0. Sair");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1: // Cliente
                    ClienteView cv = new ClienteView();
                    cv.menu();
                    break;

                case 2: // Login ADMIN, GESTÃO, GUIA
                    menuLogin("ADMIN");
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

    /**
     * Menu de login da aplicação.
     * Solicita username e password e, após validação, encaminha o utilizador
     * para o menu correspondente ao seu tipo de acesso.
     *
     * Tipos de acesso esperados:
     * ADMIN  -> AdminMenuView
     * GESTAO -> RececaoView
     * GUIA   -> GuiaMenuView
     *
     * @param tipoEsperado tipo de acesso esperado para o login (ex: "ADMIN")
     * @throws FileNotFoundException caso algum ficheiro CSV necessário não seja encontrado
     */
    public void menuLogin(String tipoEsperado) throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        String username;
        String password;

        System.out.println("\n\n***** LOGIN " + tipoEsperado + " *****");
        System.out.print("Username: ");
        username = input.next();

        System.out.print("Password: ");
        password = input.next();

        String accessType = this.loginController.validateLogin(username, password);

        if (accessType == null) {
            System.out.println("Credenciais Inválidas");
            return;
        }

        switch (accessType) {

            case "ADMIN":
                AdminMenuView av = new AdminMenuView();
                av.menu();
                break;

            case "GESTAO":
                RececaoView rv = new RececaoView();
                rv.menu();
                break;

            case "GUIA":
                GuiaMenuView gv = new GuiaMenuView(username);
                gv.menu();
                break;

            default:
                System.out.println(" Credenciais Inválidas ");
                break;
        }
    }
}
