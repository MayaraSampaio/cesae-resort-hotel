package Repositories;
import Models.Pessoa.Guia;
import Tools.FileReader;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar os Guias de Experiência
 * carregados a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class GuiaExperienciaRepository {

    /**
     * Lista de guias carregados a partir do ficheiro "guias_experiencias.csv".
     */
    private ArrayList<Guia> guiasArrayList;

    /**
     * Construtor do GuiaExperienciaRepository.
     * Carrega os guias de experiência a partir do ficheiro CSV e guarda-os num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public GuiaExperienciaRepository() throws FileNotFoundException {
        this.guiasArrayList = FileReader.readGuiasExperienciaCsvFile("cesae-resort/src/Files/guias_experiencias.csv");
    }

    /**
     * Devolve a lista de guias carregados.
     *
     * @return ArrayList com os guias de experiência do sistema
     */
    public ArrayList<Guia> getGuiasArrayList() {
        return guiasArrayList;
    }
}
