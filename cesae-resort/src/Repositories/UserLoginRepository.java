package Repositories;

import Models.UserLogin;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class UserLoginRepository {

    private ArrayList<UserLogin> usersArrayList;

    public UserLoginRepository() throws FileNotFoundException {
        this.usersArrayList = FileReader.readUsersCsvFile("cesae-resort/src/Files/logins.csv");
    }

    public ArrayList<UserLogin> getUsersArrayList() {
        return usersArrayList;
    }
}
