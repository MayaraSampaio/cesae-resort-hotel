package Repositories;
import Models.UserLogin;
import Tools.FileReader;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar os logins do sistema
 * carregados a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class UserLoginRepository {

    /**
     * Lista de utilizadores/login carregada a partir do ficheiro "logins.csv".
     */
    private ArrayList<UserLogin> usersArrayList;

    /**
     * Construtor do UserLoginRepository.
     * Carrega os logins a partir do ficheiro CSV e guarda-os num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public UserLoginRepository() throws FileNotFoundException {
        this.usersArrayList = FileReader.readUsersCsvFile("cesae-resort/src/Files/logins.csv");
    }

    /**
     * Devolve a lista de logins carregada.
     *
     * @return ArrayList com os utilizadores/login do sistema
     */
    public ArrayList<UserLogin> getUsersArrayList() {
        return usersArrayList;
    }
}
