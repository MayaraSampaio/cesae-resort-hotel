package Repositories;

import Models.VendaExperiencia;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar as vendas de experiências
 * carregadas a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class VendasExperienciasRepository {

    /**
     * Lista de vendas de experiências carregada a partir do ficheiro "vendas_experiencias.csv".
     */
    private ArrayList<VendaExperiencia> vendasExperienciasArrayList;

    /**
     * Construtor do VendasExperienciasRepository.
     * Carrega as vendas de experiências a partir do ficheiro CSV e guarda-as num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public VendasExperienciasRepository() throws FileNotFoundException {
        this.vendasExperienciasArrayList =
                FileReader.readVendasExperienciasCsvFile("cesae-resort/src/Files/vendas_experiencias.csv");
    }

    /**
     * Devolve a lista de vendas de experiências carregada.
     *
     * @return ArrayList com as vendas de experiências do sistema
     */
    public ArrayList<VendaExperiencia> getVendasExperienciasArrayList() {
        return vendasExperienciasArrayList;
    }
}
