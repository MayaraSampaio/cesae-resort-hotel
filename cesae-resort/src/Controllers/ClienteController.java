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
    /**
     * Consulta a experiência mais vendida (top-seller).
     * O cálculo é feito contando quantas vendas existem para cada experiência.
     *
     * @return String com a informação da experiência mais vendida (nome e preços),
     *         ou uma mensagem caso não seja encontrada
     */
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
    /**
     * Procura uma experiência através do seu identificador.
     *
     * @param id identificador da experiência (ex: "E01", "E02", ...)
     * @return String com o nome e preços da experiência, ou mensagem de erro caso não exista
     */
    public String encontraExperienciaPorId(String id){
        for (Experiencia experiencia : experienciasRepository.getExperienciasArrayList() ){
            if (experiencia.getId().equals(id)){
                String mensagem = "Experiência : " +experiencia.getNome()+" Preço Adulto: " +experiencia.getPrecoAdulto()+"€ | " +" Preço Criança: " +experiencia.getPrecoCrianca()+"€";
                return mensagem;
            }
        }
        return "Essa experiência não foi encontrada";
    }

    private void consultarQuartosDisponiveis() {}

    private void consultarExperienciasDisponiveis() {}

    private void consultarExperienciaFavorita() {}

    private void avaliarExperiencia() {}
}
