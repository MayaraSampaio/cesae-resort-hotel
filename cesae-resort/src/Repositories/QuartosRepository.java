package Repositories;
import Models.Quarto;
import Tools.FileReader;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar os quartos carregados do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class QuartosRepository {

    /**
     * Lista de quartos carregados a partir do ficheiro "quartos.csv".
     */
    private ArrayList<Quarto> quartosArrayList;

    /**
     * Construtor do QuartosRepository.
     * Carrega os quartos a partir do ficheiro CSV e guarda-os num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public QuartosRepository() throws FileNotFoundException {
        this.quartosArrayList = FileReader.readQuartosCsvFile("cesae-resort/src/Files/quartos.csv");
    }

    /**
     * Devolve a lista de quartos carregados.
     *
     * @return ArrayList com os quartos do sistema
     */
    public ArrayList<Quarto> getQuartosArrayList() {
        return quartosArrayList;
    }
}
