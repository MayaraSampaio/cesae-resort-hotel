package Tools;

import Models.*;
import Models.Pessoa.Cliente;
import Models.Pessoa.Guia;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileReader {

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

    public static ArrayList<Cliente> readClientesCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Cliente> clientesArray = new ArrayList<Cliente>();

        File clientesFile = new File(filePath);
        Scanner fileScanner = new Scanner(clientesFile);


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
    public static ArrayList<Experiencia> readExperienciasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Experiencia> experienciasArray = new ArrayList<Experiencia>();

        File experienciasFile = new File(filePath);
        Scanner fileScanner = new Scanner(experienciasFile);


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

    public static ArrayList<Guia> readGuiasExperienciaCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Guia> guiasArray = new ArrayList<Guia>();

        File guiasFile = new File(filePath);
        Scanner fileScanner = new Scanner(guiasFile);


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
    public static ArrayList<Quarto> readQuartosCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Quarto> quartosArray = new ArrayList<Quarto>();

        File quartosFile = new File(filePath);
        Scanner fileScanner = new Scanner(quartosFile);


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

    public static ArrayList<RatingExperiencia> readRatingExperienciaCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<RatingExperiencia> ratingExperienciaArray = new ArrayList<RatingExperiencia>();

        File ratingExperienciaFile = new File(filePath);
        Scanner fileScanner = new Scanner(ratingExperienciaFile);


        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(",");

            String newId = separatedLine[0];
            String newIdExperiencia = separatedLine[1];
            int newRatingExperiencia = Integer.parseInt(separatedLine[2]);
            int newRatingGuia = Integer.parseInt(separatedLine[3]);

            RatingExperiencia ratingExperiencia= new RatingExperiencia(newId, newIdExperiencia, newRatingExperiencia, newRatingGuia);
            ratingExperienciaArray.add(ratingExperiencia);
        }

        return ratingExperienciaArray;
    }

    public static ArrayList<Reserva> readReservasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Reserva> reservasArray = new ArrayList<Reserva>();

        File reservasFile = new File(filePath);
        Scanner fileScanner = new Scanner(reservasFile);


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


    public static ArrayList<Tipologia> readTipologiasCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<Tipologia> tipologiasArray = new ArrayList<Tipologia>();

        File tipologiasFile = new File(filePath);
        Scanner fileScanner = new Scanner(tipologiasFile);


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
