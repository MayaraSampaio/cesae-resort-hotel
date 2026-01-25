package Controllers;

import Models.Quarto;
import Models.Reserva;
import Models.Tipologia;
import Repositories.QuartosRepository;
import Repositories.ReservaRepository;
import Repositories.TipologiaRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class RececionistaController {

    private QuartosRepository quartosRepository;
    private ReservaRepository reservaRepository;
    private TipologiaRepository tipologiaRepository;

    public RececionistaController() throws FileNotFoundException {
        this.quartosRepository = new QuartosRepository();
        this.reservaRepository = new ReservaRepository();
    }
    public ArrayList<Quarto> consultaQuartosDisponiveis(){
        ArrayList<Quarto> quartosDisponiveis = new ArrayList<Quarto>();
        int ano = 2025;
        int mes = 7;
        int semana = 1;
        boolean quartoReservado = false;

        for (Quarto quarto :quartosRepository.getQuartosArrayList()){
            for(Reserva reserva : reservaRepository.getReservasArrayList()){
                if ( reserva.getNumQuarto() == quarto.getNumQuarto() &&
                        reserva.getAno() == ano &&
                        reserva.getMes() == mes &&
                        reserva.getSemana() == semana ){

                    quartoReservado = true;
                }
            }
            if (quartoReservado == false){
                quartosDisponiveis.add(quarto);
            }
        }
        return quartosDisponiveis;
    }
}
