package Repositories;

import Models.RatingExperiencia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar os ratings/avaliações das experiências
 * carregados a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class RatingsExperienciasRepository {

    /**
     * Lista de ratings das experiências carregada a partir do ficheiro "ratings_experiencias.csv".
     */
    private ArrayList<RatingExperiencia> ratingExperienciaArrayList;

    /**
     * Construtor do RatingsExperienciasRepository.
     * Carrega os ratings das experiências a partir do ficheiro CSV e guarda-os num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public RatingsExperienciasRepository() throws FileNotFoundException {
        this.ratingExperienciaArrayList = FileReader.readRatingExperienciaCsvFile(
                "cesae-resort/src/Files/ratings_experiencias.csv"
        );
    }

    /**
     * Devolve a lista de ratings das experiências carregada.
     *
     * @return ArrayList com os ratings/avaliações das experiências
     */
    public ArrayList<RatingExperiencia> getRatingExperienciaArrayList() {
        return ratingExperienciaArrayList;
    }
}
