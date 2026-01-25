package Controllers;

import Models.Experiencia;
import Models.VendaExperiencia;
import Repositories.ExperienciasRepository;
import Repositories.VendasExperienciasRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class GuiaController {

    private ExperienciasRepository experienciasRepository;
    private VendasExperienciasRepository vendasExperienciasRepository;

    public GuiaController() throws FileNotFoundException {
        this.experienciasRepository = new ExperienciasRepository();
        this.vendasExperienciasRepository = new VendasExperienciasRepository();
    }

    public ArrayList<String> consultarHistoricoExperiencias(String idGuia){
        ArrayList<String> linhas = new ArrayList<String>();
        for(Experiencia experiencia : experienciasRepository.getExperienciasArrayList()) {
            if (experiencia.getIdGuiaExperiencia().equals(idGuia)) {
                int totalAdultos = 0;
                int totalCriancas = 0;

                for (VendaExperiencia venda : vendasExperienciasRepository.getVendasExperienciasArrayList()) {
                    if (venda.getIdExperiencia().equals(experiencia.getId())) {
                        if (venda.getTipoCliente().equalsIgnoreCase("adulto")) {
                            totalAdultos++;
                        }
                        if (venda.getTipoCliente().equalsIgnoreCase("crianca")) {
                            totalCriancas++;
                        }
                    }
                }

                double totalArrecadadoDasVendas = (totalAdultos * experiencia.getPrecoAdulto()) + (totalCriancas * experiencia.getPrecoCrianca());

                linhas.add("Experiencia: "+ experiencia.getNome() +"| total adultos: "+ totalAdultos + " | total crianças:" + totalCriancas + " | " + totalArrecadadoDasVendas);
            }
        }
        return linhas;
    }
}
