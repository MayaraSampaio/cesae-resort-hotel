package Controllers;

import Models.Quarto;
import Models.Reserva;
import Models.Tipologia;
import Repositories.QuartosRepository;
import Repositories.ReservaRepository;
import Repositories.TipologiaRepository;

import java.io.FileNotFoundException;

public class AdminController {
    private ReservaRepository reservasRepository;
    private QuartosRepository quartosRepository ;
    private TipologiaRepository tipologiasRepository;

    public AdminController() throws FileNotFoundException {
        this.reservasRepository = new ReservaRepository();
        this.quartosRepository = new QuartosRepository();
        this.tipologiasRepository= new TipologiaRepository();
    }
    /**
     * Consulta a tipologia de quarto mais reservada.
     * O cálculo é feito contando quantas reservas existem para os quartos
     * pertencentes a cada tipologia.
     *
     * @return String com a tipologia mais reservada (descrição, id e número de reservas)
     * @throws FileNotFoundException caso algum ficheiro necessário não seja encontrado
     */
    public String consultarTipologiaQuartoMaisReservada() throws FileNotFoundException {
        int idTipologiaMaisReservadaAtual = 0;
        int quantidadeReservasAtual = 0;
        int countReservas = 0;

        for (Tipologia tipologia : tipologiasRepository.getTipologiasArrayList()) {
            for (Reserva reserva : reservasRepository.getReservasArrayList()) {
                int idTipologiaDoQuarto = -1;
                for (Quarto quarto : quartosRepository.getQuartosArrayList()) {
                    if (quarto.getNumQuarto() == reserva.getNumQuarto()) {
                        idTipologiaDoQuarto = quarto.getIdTipologia();
                    }
                }
                if (idTipologiaDoQuarto == tipologia.getId()) {
                    countReservas++;
                }
            }
            if (countReservas > quantidadeReservasAtual) {
                quantidadeReservasAtual = countReservas;
                idTipologiaMaisReservadaAtual = tipologia.getId();
            }
        }
        String descricao = "";

        for (Tipologia tipologia : tipologiasRepository.getTipologiasArrayList()) {
            if (tipologia.getId() == idTipologiaMaisReservadaAtual) {
                descricao = tipologia.getDescricao();
            }
        }
        return "Tipologia mais reservada: " + descricao + "| id =" + idTipologiaMaisReservadaAtual + " | Reservas: " + quantidadeReservasAtual;
    }

    public int consultarTotalReservas() {
        return 0;
    }
    public double consultarTotalReceitas() {
        return 0;
    }
    public double consultarReceitasMensais() {
        return 0;
    }
    public String consultarExperienciaMaisProcuradaAdultos() {
        return "";
    }
    public String consultarExperienciaMaisProcuradaCriancas() {
        return "";
    }
    public String consultarExperienciaMaisLucrativa() {
        return "";
    }
    public String consultarExperienciaMenosLucrativa() {
        return "";
    }
    public String consultarQuartoMelhorPrecoSemana() {
        return "";
    }
    public boolean adicionarNovoLogin() {
        return false;
    }
}
