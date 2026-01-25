package Repositories;

import Models.Tipologia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar as tipologias de quarto
 * carregadas a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class TipologiaRepository {

    /**
     * Lista de tipologias carregada a partir do ficheiro "tipologia.csv".
     */
    private ArrayList<Tipologia> tipologiasArrayList;

    /**
     * Construtor do TipologiaRepository.
     * Carrega as tipologias a partir do ficheiro CSV e guarda-as num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public TipologiaRepository() throws FileNotFoundException {
        this.tipologiasArrayList = FileReader.readTipologiasCsvFile("cesae-resort/src/Files/tipologia.csv");
    }

    /**
     * Devolve a lista de tipologias carregadas.
     *
     * @return ArrayList com as tipologias de quarto do sistema
     */
    public ArrayList<Tipologia> getTipologiasArrayList() {
        return tipologiasArrayList;
    }
}
