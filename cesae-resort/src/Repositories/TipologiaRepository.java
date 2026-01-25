package Repositories;

import Models.Tipologia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class TipologiaRepository {
    private ArrayList<Tipologia> tipologiasArrayList;

    public TipologiaRepository() throws FileNotFoundException {
        this.tipologiasArrayList = FileReader.readTipologiasCsvFile("cesae-resort/src/Files/tipologia.csv");
    }

    public ArrayList<Tipologia> getTipologiasArrayList() {
        return tipologiasArrayList;
    }
}
