package Controllers;

import Models.Experiencia;
import Models.VendaExperiencia;
import Repositories.ExperienciasRepository;
import Repositories.RatingsExperienciasRepository;
import Repositories.VendasExperienciasRepository;

import java.io.FileNotFoundException;

public class ClienteController {

    private ExperienciasRepository experienciasRepository;
    private VendasExperienciasRepository vendasExperienciasRepository;

    public ClienteController() throws FileNotFoundException {
        this.experienciasRepository = new ExperienciasRepository();
        this.vendasExperienciasRepository = new VendasExperienciasRepository();
    }

    public String consultaExperienciaMaisVendida() {
        String idAtualExperiencia ="";
        int maiorNumeroDeVendaAtual = 0;

        for (Experiencia experiencia : experienciasRepository.getExperienciasArrayList() ){

           int contaNumeroVendas = 0;
           for(VendaExperiencia venda : vendasExperienciasRepository.getVendasExperienciasArrayList()){
               if (experiencia.getId().equals(venda.getIdExperiencia())){
                   contaNumeroVendas++;
               }

               if (contaNumeroVendas > maiorNumeroDeVendaAtual){
                   maiorNumeroDeVendaAtual = contaNumeroVendas;
                   idAtualExperiencia = experiencia.getId();
                   contaNumeroVendas = 0;
               }
           }

        }

        return encontraExperienciaPorId(idAtualExperiencia);
    }

    public String encontraExperienciaPorId(String id){
        for (Experiencia experiencia : experienciasRepository.getExperienciasArrayList() ){
            if (experiencia.getId().equals(id)){
                String mensagem = "Experiência : " +experiencia.getNome()+" Preço Adulto: " +experiencia.getPrecoAdulto()+"€ | " +" Preço Criança: " +experiencia.getPrecoCrianca()+"€";
                return mensagem;
            }
        }

        return "Essa experiência não foi encontrada";
    }
}
