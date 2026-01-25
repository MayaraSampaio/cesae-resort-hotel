package Repositories;
import Models.RatingExperiencia;
import Tools.FileReader;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class RatingsExperienciasRepository {

    private ArrayList<RatingExperiencia> ratingExperienciaArrayList;

    public RatingsExperienciasRepository() throws FileNotFoundException {
        this.ratingExperienciaArrayList = FileReader.readRatingExperienciaCsvFile("cesae-resort/src/Files/ratings_experiencias.csv");
    }

    public ArrayList<RatingExperiencia> getRatingExperienciaArrayList() {
        return ratingExperienciaArrayList;
    }
}
