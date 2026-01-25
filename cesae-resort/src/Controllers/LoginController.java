package Controllers;

import Models.UserLogin;
import Repositories.UserLoginRepository;

import java.io.FileNotFoundException;

public class LoginController {

    private UserLoginRepository usersRepository;

    public LoginController() throws FileNotFoundException {
        this.usersRepository = new UserLoginRepository();
    }

    public String validateLogin(String usernameInput, String passwordInput){

        for(UserLogin userAtual: this.usersRepository.getUsersArrayList()){
            if(userAtual.getUsername().equals(usernameInput) && userAtual.getPassword().equals(passwordInput)){
                return userAtual.getTipoAcesso();
            }
        }

        return "ERROR";

    }
}
