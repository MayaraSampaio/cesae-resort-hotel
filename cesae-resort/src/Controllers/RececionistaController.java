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

    /**
     * Obtém a lista de quartos disponíveis para uma semana específica.
     * Um quarto é considerado disponível se não existir nenhuma reserva para o mesmo
     * número de quarto no ano, mês e semana definidos.
     *
     * @return ArrayList com os quartos disponíveis
     */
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


    public ArrayList<String> consultarQuartosReservados() {
        return null;
    }
    public ArrayList<String> consultarReservasAtuais() {
        return null;
    }
    public boolean efetuarReserva() {
        return false;
    }
    public boolean reservarExperiencia() {
        return false;
    }
}
