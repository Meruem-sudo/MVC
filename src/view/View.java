package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import eccezioni.*;
import model.Dipendente;
import model.Manager;
import model.Persona;
import util.ruoloManager;


public class View {
	
	
	
	private Scanner input=new Scanner(System.in);


	public int leggiInt(String info) {
        boolean error;
        int num = 0;
        do {
            error = false;
            try {
                System.out.println(info);
                num = Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("non hai inserito un numero");
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return num;
    }

    public Double leggiDouble(String info) {
        boolean error;
        Double num = 0.0;
        do {
            error = false;
            try {
                System.out.println(info);
                num = Double.parseDouble(input.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("non hai inserito un numero");
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return num;
    }

	
	public String leggiStringa(String info)
	{
		System.out.println(info);
		return input.nextLine();
	}


    public LocalDate leggiDate(String info) {
        boolean error;
        LocalDate d = null;
        do {
            error = false;
            try {
                System.out.println(info);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                d = LocalDate.parse(input.nextLine(),formatter);
                //num = Integer.parseInt(input.nextLine());

            } catch (DateTimeParseException e) {
                System.out.println("Data nel formato errato");
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return d;
    }
    public LocalDate leggiDateAssunzione(String info) {
        boolean error;
        LocalDate d = null;
        do {
            error = false;
            try {
                System.out.println(info);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                d = LocalDate.parse(input.nextLine(),formatter);
                if (d.isBefore(LocalDate.now()) || d.isAfter(LocalDate.now().plusMonths(3))){
                    throw new DataAssunzioneException("Data di assunzione non valida! Deve essere +" +
                            "compresa tra oggi fino ad un massimo di 3 mesi.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Data nel formato errato");
                error = true;
            } catch (DataAssunzioneException e) {
                System.out.println(e);
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return d;
    }


    public Double leggiStipendioDipendente(String info) {
        boolean error;
        Double num = 0.0;
        do {
            error = false;
            try {
                System.out.println(info);
                num = Double.parseDouble(input.nextLine());
                if (num<1200 || num>1500){
                    throw new StipendioException("Hai inserito uno stipendio" +
                            " non compreso tra i 1200 e i 1500 euro. ");
                }

            } catch (NumberFormatException e) {
                System.out.println("non hai inserito un numero");
                error = true;
            }
            catch (StipendioException e){
                System.out.println(e);
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return num;
    }

    public Double leggiStipendioManager(String info, String ruolo) {
        boolean error;
        Double num = 0.0;
        do {
            error = false;
            try {
                System.out.println(info);
                num = Double.parseDouble(input.nextLine());
                switch (ruolo){
                    case "PROJECT_MANAGER":
                        if (num<1500 || num>1700){
                            throw new StipendioException("Hai inserito uno stipendio" +
                                    " non compreso tra i 1500 e i 1700 euro. ");
                        }
                        break;
                    case "TEAM_LEADER":
                        if (num<1700 || num>1900){
                            throw new StipendioException("Hai inserito uno stipendio" +
                                    " non compreso tra i 1500 e i 1700 euro. ");
                        }
                        break;
                    case "TOP_MANAGER":
                        if (num<1900 || num>2000){
                            throw new StipendioException("Hai inserito uno stipendio" +
                                    " non compreso tra i 1500 e i 1700 euro. ");
                        }
                        break;
                    default:
                        System.out.println("Non lo so quale caso possa essere");
                        break;
                }


            } catch (NumberFormatException e) {
                System.out.println("non hai inserito un numero");
                error = true;
            }
            catch (StipendioException e){
                System.out.println(e);
                error = true;
            }
            //return input.nextInt();
        }while(error);
        return num;
    }


	
	public void stampaPersona(Persona p)
	{
		System.out.println(p);
		
	}
	
	public void stampaPersona(ArrayList<Persona> array) {
		System.out.println(array);
	}

//    public void stampaPersona(LinkedList<Persona> array) {
//        System.out.println(array);
//    }
	
	
	
	public int menuAvvio()
	{
		System.out.println("***GESTISCI PERSONA***");
		System.out.println("1) Inserisci");
		System.out.println("2) stampa ALL");
        System.out.println("3) stampa con CF");
        System.out.println("4) elimina con CF");
        System.out.println("5) modifica con CF");
        System.out.println("0) Esci");
		
		return leggiInt("Fai una scelta: ");
		
	}

    public String scegliRuolo(){

        boolean flag = true;
        Persona p;
        do {
            System.out.println("*** SCEGLI IL RUOLO ***");
            System.out.println("1) PROJECT_MANAGER");
            System.out.println("2) TEAM_LEADER");
            System.out.println("3) TOP_MANAGER");
            switch (leggiInt("Fai una scelta ")){
                case 1:
                    return ruoloManager.PROJECT_MANAGER.toString();
                case 2:
                    return ruoloManager.TEAM_LEADER.toString();
                case 3:
                    return ruoloManager.TOP_MANAGER.toString();
                default:
                    System.out.println("Non hai scelto un numero valido");
                    break;
            }
        }while (flag);

        return null;
    }

    public Persona scegliTipoPersona(){

        boolean flag = true;
        Persona p;
        do {
            System.out.println("*** SCEGLI TIPO DI PERSONA ***");
            System.out.println("1) Persona");
            System.out.println("2) Dipendente");
            System.out.println("3) Manager");
            switch (leggiInt("Fai una scelta ")){
                case 1:
                    p = new Persona();
                    return p;
                case 2:
                    p = new Dipendente();
                    return p;
                case 3:
                    p = new Manager();
                    return p;
                default:
                    System.out.println("Non hai scelto un numero valido");
                    break;
            }
        }while (flag);

    return null;
    }
	
   public void formModifica(Persona p) {
       String nome;
       System.out.println("nome[" + p.getNome() + "]:");
       nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
       if (!nome.isEmpty()) p.setNome(nome);

       System.out.println("cognome[" + p.getCognome() + "]:");
       nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
       if (!nome.isEmpty()) p.setCognome(nome);

       System.out.println("data di nascita[" + p.getDataNascita().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "]:");
       nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
       try {
           if (!nome.isEmpty()) p.setDataNascita(LocalDate.parse(nome));
       }catch(DateTimeParseException e) {
           System.out.println(e.getMessage());
       }
       boolean error;
       do {
           error = false;
           System.out.println("Codice fiscale[" + p.getCodiceFiscale() + "]:");
           nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti").toUpperCase();
        try {
            if (!nome.isEmpty() && !p.getCodiceFiscale().equals(nome)) p.setCodiceFiscale(nome);
        }catch (CodiceFiscaleFormatException e) {
            error = true;
        }
        }while(error);
   }
    public void stampaHashMap(HashMap<Integer,Persona> map){
        for (Map.Entry<Integer, Persona> entry : map.entrySet()){
            Integer key = entry.getKey();
            Persona p2= entry.getValue();
            System.out.println(p2.getClass().getSimpleName() + " " + p2);
        }
    }

    public void stampaOggetto(HashMap<Integer,Persona> map,Integer num){
        System.out.println(map.get(num));
    }

    public void initPersona(Persona p) {
        boolean error;
        do {
            error = false;
            try {
                //p.setId();
                p.setCodiceFiscale(leggiStringa("Inserisci il CF: ").toUpperCase());
            } catch (CodiceFiscaleFormatException e) {
                System.out.println(e.getMessage());
                error = true;
            }
        }while(error);
        p.setNome(leggiStringa("Inserisci il nome: "));
        p.setCognome(leggiStringa("Inserisci il cognome:"));
        do {
            error = false;
            try {
                p.setDataNascita(leggiDate("Inserisci la data di nascita(gg/mm/aaaa): "));
            } catch (DateFormatException e) {
                System.out.println(e.getMessage());
                error = true;
            }
        }while(error);
        if (p instanceof Manager){
            ((Manager)p).setDataAssunzione(leggiDateAssunzione("Inserisci la data di assunzione"));
            ((Manager)p).setRuolo(scegliRuolo());
            ((Manager)p).setStipendio(leggiStipendioManager("Inserisci lo stipendio: ",((Manager) p).getRuolo()));
        }
        else if (p instanceof Dipendente){

            ((Dipendente)p).setStipendio(leggiStipendioDipendente("Inserisci lo stipendio: "));
            ((Dipendente)p).setDataAssunzione(leggiDateAssunzione("Inserisci la data di assunzione"));
        }
    }

    public int menuRicerca()
    {
        System.out.println("*** SCEGLI IL TIPO DI RICERCA ***");
        System.out.println("1) Codice Fiscale");
        System.out.println("2) Chiave");
        System.out.println("3) Stipendio");

        return leggiInt("Fai una scelta: ");

    }



    public void stampaStipendio(HashMap<Integer,Persona> map,ArrayList<Integer> list)
    {
        for (Integer i : list){
            stampaOggetto(map,i);
        }

    }

    public int menuEliminazione()
    {
        System.out.println("*** SCEGLI IL TIPO DI CANCELLAZIONE ***");
        System.out.println("1) Codice Fiscale");
        System.out.println("2) Chiave");

        return leggiInt("Fai una scelta: ");

    }
}
