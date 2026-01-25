package Views;

import Controllers.GuiaController;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class GuiaMenuView {
    private GuiaController guiaController;
    private String idGuia;

    public GuiaMenuView(String idGuia) throws FileNotFoundException {
        this.guiaController= new GuiaController();
        this.idGuia = idGuia;
    }


    public void menu() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n\n***** MENU GUIA DE EXPERIÊNCIA *****");
            System.out.println("1. Consultar Histórico de Experiências");
            System.out.println("0. Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    consultarHistoricoExperiencias(idGuia);
                    break;

                case 0:
                    System.out.println("A voltar ⍈");
                    break;

                default:
                    System.out.println("Opção Inválida: " + opcao );
                    break;
            }

        } while (opcao != 0);
    }

    private void consultarHistoricoExperiencias(String idGuia) {
        System.out.println("**** Consulta histórico de experiencias: ****");

        for (String linha : guiaController.consultarHistoricoExperiencias(idGuia)) {
            System.out.println(linha);
        }
    }

}
