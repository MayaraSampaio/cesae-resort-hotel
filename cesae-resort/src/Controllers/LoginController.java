package Controllers;

import Models.UserLogin;
import Repositories.UserLoginRepository;

import java.io.FileNotFoundException;

public class LoginController {

    private UserLoginRepository usersRepository;

    public LoginController() throws FileNotFoundException {
        this.usersRepository = new UserLoginRepository();
    }
    /**
     * Valida credenciais de login comparando o username e password fornecidos
     * com os utilizadores carregados do ficheiro CSV.
     *
     * @param usernameInput username introduzido pelo utilizador
     * @param passwordInput password introduzida pelo utilizador
     * @return tipo de acesso ("ADMIN", "GESTAO", "GUIA") se for válido,
     *         ou "ERROR" se as credenciais forem inválidas
     */
    public String validateLogin(String usernameInput, String passwordInput){

        for(UserLogin userAtual: this.usersRepository.getUsersArrayList()){
            if(userAtual.getUsername().equals(usernameInput) && userAtual.getPassword().equals(passwordInput)){
                return userAtual.getTipoAcesso();
            }
        }

        return "ERROR";

    }
}
