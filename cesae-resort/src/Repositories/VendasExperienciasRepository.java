package Repositories;

import Models.VendaExperiencia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class VendasExperienciasRepository {

    private ArrayList<VendaExperiencia> vendasExperienciasArrayList;

    public VendasExperienciasRepository() throws FileNotFoundException {
        this.vendasExperienciasArrayList = FileReader.readVendasExperienciasCsvFile("cesae-resort/src/Files/vendas_experiencias.csv");
    }

    public ArrayList<VendaExperiencia> getVendasExperienciasArrayList() {
        return vendasExperienciasArrayList;
    }
}
