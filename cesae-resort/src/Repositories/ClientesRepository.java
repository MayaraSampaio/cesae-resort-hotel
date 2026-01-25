package Repositories;

import Models.Pessoa.Cliente;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar os clientes carregados do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class ClientesRepository {

    /**
     * Lista de clientes carregados a partir do ficheiro "clientes.csv".
     */
    private ArrayList<Cliente> clientesArrayList;

    /**
     * Construtor do ClientesRepository.
     * Carrega os clientes a partir do ficheiro CSV e guarda-os num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public ClientesRepository() throws FileNotFoundException, FileNotFoundException {
        this.clientesArrayList = FileReader.readClientesCsvFile("cesae-resort/src/Files/clientes.csv");
    }

    /**
     * Devolve a lista de clientes carregados.
     *
     * @return ArrayList com os clientes do sistema
     */
    public ArrayList<Cliente> getSalesArrayList() {
        return clientesArrayList;
    }
}
