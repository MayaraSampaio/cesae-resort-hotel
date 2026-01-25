package Tools;

import Models.*;
import Models.Pessoa.Cliente;
import Models.Pessoa.Guia;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe utilitária responsável por ler ficheiros CSV do projeto e converter os dados
 * em ArrayLists de objetos do respetivo modelo (UserLogin, Cliente, Experiencia, etc.).
 *
 * Cada método segue o mesmo padrão:
 * 1) Abrir o ficheiro com Scanner
 * 2) Ignorar a primeira linha (cabeçalho)
 * 3) Ler linha a linha com split(",")
 * 4) Criar o objeto e adicionar ao ArrayList
 */
public class FileReader {

    /**
     * Lê o ficheiro CSV de logins e devolve uma lista de utilizadores com acesso ao sistema.
     *
     * Estrutura esperada do CSV:
     * username,password,tipo_acesso
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de UserLogin carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<UserLogin> readUsersCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<UserLogin> usersArray = new ArrayList<UserLogin>();

        File usersFile = new File(filePath);
        Scanner fileScanner = new Scanner(usersFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newUsername = separatedLine[0];
            String newUserPassword = separatedLine[1];
            String newUserType = separatedLine[2];

            UserLogin newUser = new UserLogin(newUsername, newUserPassword, newUserType);
            usersArray.add(newUser);
        }

        return usersArray;
    }

    /**
     * Lê o ficheiro CSV de clientes e devolve uma lista de clientes do resort.
     *
     * Estrutura esperada do CSV:
     * id,nome,nacionalidade,email,telemovel,data_nascimento,consentimento_marketing
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Cliente carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Cliente> readClientesCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Cliente> clientesArray = new ArrayList<Cliente>();

        File clientesFile = new File(filePath);
        Scanner fileScanner = new Scanner(clientesFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newNome = separatedLine[1];
            String newNacionalidade = separatedLine[2];
            String newEmail = separatedLine[3];
            String newTelemovel = separatedLine[4];
            String newDataNascimento = separatedLine[5];
            boolean newConsentimentoMarketing = Boolean.parseBoolean(separatedLine[6]);

            Cliente newCliente = new Cliente(newId, newNome, newNacionalidade, newEmail, newTelemovel, newDataNascimento, newConsentimentoMarketing);
            clientesArray.add(newCliente);
        }

        return clientesArray;
    }

    /**
     * Lê o ficheiro CSV de experiências e devolve uma lista de experiências disponíveis.
     *
     * Estrutura esperada do CSV:
     * id,nome,id_guia_experiencia,preco_adulto,preco_crianca
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Experiencia carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Experiencia> readExperienciasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Experiencia> experienciasArray = new ArrayList<Experiencia>();

        File experienciasFile = new File(filePath);
        Scanner fileScanner = new Scanner(experienciasFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newNome = separatedLine[1];
            String newIdGuiaExperiencia = separatedLine[2];
            double newPrecoAdulto = Double.parseDouble(separatedLine[3]);
            double newPrecoCrianca = Double.parseDouble(separatedLine[4]);

            Experiencia newExperiencia = new Experiencia(newId, newNome, newIdGuiaExperiencia, newPrecoAdulto, newPrecoCrianca);
            experienciasArray.add(newExperiencia);
        }

        return experienciasArray;
    }

    /**
     * Lê o ficheiro CSV de guias de experiência e devolve uma lista de guias.
     *
     * Estrutura esperada do CSV:
     * id,nome,nacionalidade,email,telemovel
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Guia carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Guia> readGuiasExperienciaCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Guia> guiasArray = new ArrayList<Guia>();

        File guiasFile = new File(filePath);
        Scanner fileScanner = new Scanner(guiasFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newNome = separatedLine[1];
            String newNacionalidade = separatedLine[2];
            String newEmail = separatedLine[3];
            String newTelemovel = separatedLine[4];

            Guia newGuia = new Guia(newId, newNome, newNacionalidade, newEmail, newTelemovel);
            guiasArray.add(newGuia);
        }

        return guiasArray;
    }

    /**
     * Lê o ficheiro CSV de quartos e devolve uma lista de quartos.
     *
     * Estrutura esperada do CSV:
     * num_quarto,id_tipologia
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Quarto carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Quarto> readQuartosCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Quarto> quartosArray = new ArrayList<Quarto>();

        File quartosFile = new File(filePath);
        Scanner fileScanner = new Scanner(quartosFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            int newNumQuarto = Integer.parseInt(separatedLine[0]);
            int newIdTipologia = Integer.parseInt(separatedLine[1]);

            Quarto newQuarto = new Quarto(newNumQuarto, newIdTipologia);
            quartosArray.add(newQuarto);
        }

        return quartosArray;
    }

    /**
     * Lê o ficheiro CSV de ratings/avaliações das experiências e devolve uma lista de ratings.
     *
     * Estrutura esperada do CSV:
     * id,id_experiencia,rating_experiencia,rating_guia
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de RatingExperiencia carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<RatingExperiencia> readRatingExperienciaCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<RatingExperiencia> ratingExperienciaArray = new ArrayList<RatingExperiencia>();

        File ratingExperienciaFile = new File(filePath);
        Scanner fileScanner = new Scanner(ratingExperienciaFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newIdExperiencia = separatedLine[1];
            int newRatingExperiencia = Integer.parseInt(separatedLine[2]);
            int newRatingGuia = Integer.parseInt(separatedLine[3]);

            RatingExperiencia ratingExperiencia = new RatingExperiencia(newId, newIdExperiencia, newRatingExperiencia, newRatingGuia);
            ratingExperienciaArray.add(ratingExperiencia);
        }

        return ratingExperienciaArray;
    }

    /**
     * Lê o ficheiro CSV de reservas de quartos e devolve uma lista de reservas.
     *
     * Estrutura esperada do CSV:
     * id,num_quarto,id_cliente,ano,mes,semana
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Reserva carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Reserva> readReservasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Reserva> reservasArray = new ArrayList<Reserva>();

        File reservasFile = new File(filePath);
        Scanner fileScanner = new Scanner(reservasFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            int newNumQuarto = Integer.parseInt(separatedLine[1]);
            String newIdCliente = separatedLine[2];
            int newAno = Integer.parseInt(separatedLine[3]);
            int newMes = Integer.parseInt(separatedLine[4]);
            int newSemana = Integer.parseInt(separatedLine[5]);

            Reserva newReserva = new Reserva(newId, newNumQuarto, newIdCliente, newAno, newMes, newSemana);
            reservasArray.add(newReserva);
        }

        return reservasArray;
    }

    /**
     * Lê o ficheiro CSV de tipologias de quartos e devolve uma lista de tipologias.
     *
     * Estrutura esperada do CSV:
     * id,descricao,preco_por_semana
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de Tipologia carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<Tipologia> readTipologiasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Tipologia> tipologiasArray = new ArrayList<Tipologia>();

        File tipologiasFile = new File(filePath);
        Scanner fileScanner = new Scanner(tipologiasFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            int newId = Integer.parseInt(separatedLine[0]);
            String newDescricao = separatedLine[1];
            double newPrecoPorSemana = Double.parseDouble(separatedLine[2]);

            Tipologia newTipologia = new Tipologia(newId, newDescricao, newPrecoPorSemana);
            tipologiasArray.add(newTipologia);
        }

        return tipologiasArray;
    }

    /**
     * Lê o ficheiro CSV de vendas de experiências e devolve uma lista de vendas.
     *
     * Estrutura esperada do CSV:
     * id,id_experiencia,tipo_cliente,ano,mes
     *
     * @param filePath caminho do ficheiro CSV
     * @return ArrayList de VendaExperiencia carregado a partir do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static ArrayList<VendaExperiencia> readVendasExperienciasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<VendaExperiencia> vendasArray = new ArrayList<VendaExperiencia>();

        File vendasFile = new File(filePath);
        Scanner fileScanner = new Scanner(vendasFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newIdExperiencia = separatedLine[1];
            String newTipoCliente = separatedLine[2];
            int newAno = Integer.parseInt(separatedLine[3]);
            int newMes = Integer.parseInt(separatedLine[4]);

            VendaExperiencia newVenda = new VendaExperiencia(newId, newIdExperiencia, newTipoCliente, newAno, newMes);
            vendasArray.add(newVenda);
        }

        return vendasArray;
    }
}
