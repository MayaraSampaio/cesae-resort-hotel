package Repositories;

import Models.Quarto;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class QuartosRepository {
    private ArrayList<Quarto> quartosArrayList;

    public QuartosRepository() throws FileNotFoundException {
        this.quartosArrayList = FileReader.readQuartosCsvFile("cesae-resort/src/Files/quartos.csv");
    }

    public ArrayList<Quarto> getQuartosArrayList() {
        return quartosArrayList;
    }
}
