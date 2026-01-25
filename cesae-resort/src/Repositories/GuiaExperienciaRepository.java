package Repositories;

import Models.Pessoa.Guia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class GuiaExperienciaRepository {

    private ArrayList<Guia> guiasArrayList;

    public GuiaExperienciaRepository() throws FileNotFoundException {
        this.guiasArrayList = FileReader.readGuiasExperienciaCsvFile("cesae-resort/src/Files/guias_experiencias.csv");
    }

    public ArrayList<Guia> getGuiasArrayList() {
        return guiasArrayList;
    }
}
