package Repositories;

import Models.Reserva;
import Tools.FileReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class ReservaRepository {

    private ArrayList<Reserva> reservasArrayList;

    public ReservaRepository() throws FileNotFoundException {
        this.reservasArrayList = FileReader.readReservasCsvFile("cesae-resort/src/Files/reservas_quartos.csv");
    }

    public ArrayList<Reserva> getReservasArrayList() {
        return reservasArrayList;
    }
}
