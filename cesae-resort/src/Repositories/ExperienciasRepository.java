package Repositories;

import Models.Experiencia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ExperienciasRepository {
    private ArrayList<Experiencia> experienciasArrayList;

    public ExperienciasRepository() throws FileNotFoundException {
        this.experienciasArrayList = FileReader.readExperienciasCsvFile("cesae-resort/src/Files/experiencias.csv");
    }

    public ArrayList<Experiencia> getExperienciasArrayList() {
        return experienciasArrayList;
    }
}
