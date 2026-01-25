package Views;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class GuiaMenuView {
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
                    //consultarHistoricoExperiencias();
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

}
