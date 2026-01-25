package Repositories;
import Models.Reserva;
import Tools.FileReader;
import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Repository responsável por armazenar e disponibilizar as reservas de quartos
 * carregadas a partir do ficheiro CSV.
 * Os dados são carregados no construtor através do método de leitura presente na classe FileReader.
 */
public class ReservaRepository {

    /**
     * Lista de reservas carregada a partir do ficheiro "reservas_quartos.csv".
     */
    private ArrayList<Reserva> reservasArrayList;

    /**
     * Construtor do ReservaRepository.
     * Carrega as reservas a partir do ficheiro CSV e guarda-as num ArrayList.
     *
     * @throws FileNotFoundException caso o ficheiro CSV não seja encontrado
     */
    public ReservaRepository() throws FileNotFoundException {
        this.reservasArrayList = FileReader.readReservasCsvFile("cesae-resort/src/Files/reservas_quartos.csv");
    }

    /**
     * Devolve a lista de reservas carregadas.
     *
     * @return ArrayList com as reservas de quartos do sistema
     */
    public ArrayList<Reserva> getReservasArrayList() {
        return reservasArrayList;
    }
}
