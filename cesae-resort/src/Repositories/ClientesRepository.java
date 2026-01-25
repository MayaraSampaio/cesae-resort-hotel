package Repositories;

import Models.Pessoa.Cliente;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ClientesRepository {

    private ArrayList<Cliente> clientesArrayList;

    public ClientesRepository() throws FileNotFoundException, FileNotFoundException {
        this.clientesArrayList = FileReader.readClientesCsvFile("cesae-resort/src/Files/clientes.csv");
    }

    public ArrayList<Cliente> getSalesArrayList() {
        return clientesArrayList;
    }
}
