package Repositories;

import Models.Experiencia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar as experiências carregadas do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class ExperienciasRepository {

    /**
     * Lista de experiências carregadas a partir do ficheiro "experiencias.csv".
     */
    private ArrayList<Experiencia> experienciasArrayList;

    /**
     * Construtor do ExperienciasRepository.
     * Carrega as experiências a partir do ficheiro CSV e guarda-as num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public ExperienciasRepository() throws FileNotFoundException {
        this.experienciasArrayList = FileReader.readExperienciasCsvFile("cesae-resort/src/Files/experiencias.csv");
    }

    /**
     * Devolve a lista de experiências carregadas.
     *
     * @return ArrayList com as experiências do sistema
     */
    public ArrayList<Experiencia> getExperienciasArrayList() {
        return experienciasArrayList;
    }
}
