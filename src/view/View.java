package view;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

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
                                    " non compreso tra i 1700 e i 1900 euro. ");
                        }
                        break;
                    case "TOP_MANAGER":
                        if (num<1900 || num>2000){
                            throw new StipendioException("Hai inserito uno stipendio" +
                                    " non compreso tra i 1900 e i 2000 euro. ");
                        }
                        break;
                    default:
                        System.out.println("Non lo so quale caso possa essere");
                        break;
                }
            } catch (NumberFormatException | StipendioException e) {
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
		System.out.println("2) Stampa ALL");
        System.out.println("3) Stampa con ricerca personalizzata");
        System.out.println("4) Elimina con ricerca personalizzata");
        System.out.println("5) Modifica con ricerca personalizzata");
        System.out.println("6) Stampa categoria");
        System.out.println("7) Promozione");
        System.out.println("0) Esci");
		
		return leggiInt("Fai una scelta: ");
		
	}

    public String scegliRuolo() throws RuoloException{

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
                    throw new RuoloException("Non hai inserito un numero corretto");
            }
        }while (flag);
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

       boolean error;
       do {
           error = false;
           System.out.println("data di nascita[" + p.getDataNascita().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "]:");
           nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
           try {
               if (!nome.isEmpty()) {
                   LocalDate data = LocalDate.parse(nome,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                   Integer eta = Period.between(data,LocalDate.now()).getYears();
                   if(p instanceof Dipendente){
                       if (eta<18) throw new DataDiNascitaException("La persona deve avere almeno 18 anni");

                   } else if (p instanceof Persona) {
                       if (eta<16) throw new DataDiNascitaException("La persona deve avere almeno 16 anni");
                   }
                   p.setDataNascita(LocalDate.parse(nome,DateTimeFormatter.ofPattern("dd/MM/yyyy")));
               }
           }catch(DateTimeParseException | DataDiNascitaException e) {
               System.out.println(e.getMessage());
               error = true;
           }
       }while(error);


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

       if (p instanceof Manager){
           do {
               error = true;
               System.out.println("Data di assunzione: " + ((Manager) p).getDataAssunzione().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
               nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
               try {
                   if (!nome.isEmpty()) ((Manager) p).setDataAssunzione(LocalDate.parse(nome));
               } catch (RuntimeException e) {
                   System.out.println(e.getMessage());
                   error = false;
               }
           }while (!error);
           do {
               error = true;
               System.out.println("Ruolo: " + ((Manager) p).getRuolo());
               nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
               try {
                   if (!nome.isEmpty()) ((Manager) p).setRuolo(scegliRuolo());
               } catch (RuoloException e) {
                   System.out.println(e.getMessage());
                   error = false;
               }
           }while (!error);
           do {
               error = true;
               System.out.println("Stipendio: " + ((Manager) p).getStipendio());
               nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
               try {
                   if (!nome.isEmpty()) ((Manager) p).setStipendio((Double.parseDouble(nome)),((Manager)p).getMinManager(),((Manager)p).getMaxManager());
               } catch (RuntimeException e) {
                   System.out.println(e.getMessage());
                   error = false;
               }
           } while (!error);
       }
       else if (p instanceof Dipendente) {
           do {
               error = true;
               System.out.println("Stipendio: " + ((Dipendente) p).getStipendio());
               nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
               try {
                   if (!nome.isEmpty()) ((Dipendente) p).setStipendio((Double.parseDouble(nome)),((Dipendente)p).getMinDipendente(),((Dipendente)p).getMinDipendente());
               } catch (RuntimeException e) {
                   System.out.println(e.getMessage());
                   error = false;
               }
           } while (!error);
           do {
               error = true;
               System.out.println("Data di assunzione: " + ((Dipendente) p).getDataAssunzione().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
               nome = leggiStringa("inserisci nuovo valore per modificare, invio altrimenti");
               try {
                   if (!nome.isEmpty()) ((Dipendente) p).setDataAssunzione(LocalDate.parse(nome));
               } catch (RuntimeException e) {
                   System.out.println(e.getMessage());
                   error = false;
               }
           }while (!error);
       }
   }
    public void stampaHashMap(HashMap<Integer,Persona> map){
        for (Map.Entry<Integer, Persona> entry : map.entrySet()){
            Integer key = entry.getKey();
            Persona p2= entry.getValue();
            System.out.println(p2.getClass().getSimpleName() + " key:" + key + " " + p2);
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
            try{
                ((Manager)p).setRuolo(scegliRuolo());
            }catch(StipendioException e){
                System.out.println(e);
            }
            ((Manager)p).setStipendio(leggiStipendioManager("Inserisci lo stipendio: ",((Manager) p).getRuolo()),((Manager)p).getMinManager(),((Manager)p).getMaxManager());
        }
        else if (p instanceof Dipendente){

            ((Dipendente)p).setStipendio(leggiStipendioDipendente("Inserisci lo stipendio: "),((Dipendente)p).getMinDipendente(),((Dipendente)p).getMaxDipendente());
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

    public int menuSceltaCfChiaveModifica()
    {
        System.out.println("*** SCEGLI IL TIPO DI RICERCA PER LA MODIFICA ***");
        System.out.println("1) Codice Fiscale");
        System.out.println("2) Chiave");

        return leggiInt("Fai una scelta: ");

    }

    public int menuSceltaCfChiaveCancellazione()
    {
        System.out.println("*** SCEGLI IL TIPO DI RICERCA PER LA CANCELLAZIONE ***");
        System.out.println("1) Codice Fiscale");
        System.out.println("2) Chiave");

        return leggiInt("Fai una scelta: ");

    }
    public int menuSceltaCfChiavePromozione()
    {
        System.out.println("*** SCEGLI IL TIPO DI RICERCA PER LA MODIFICA ***");
        System.out.println("1) Codice Fiscale");
        System.out.println("2) Chiave");

        return leggiInt("Fai una scelta: ");

    }

    public Persona istanziaTipoPersona(Persona p){

        switch (p.getClass().getSimpleName()){
            case "Persona":
                p = new Persona(p);
                return p;
            case "Dipendente":
                p = new Dipendente(p);
                return p;
            case "Manager":
                p = new Manager(p);
                return p;
            default:
                System.out.println("Non hai scelto un numero valido");
                break;
        }
            return null;
        }

        public void clonaPersona (Persona daClonare,Persona clonata){
            if (clonata instanceof Manager){
                ((Manager)clonata).setDataAssunzione(((Manager)daClonare).getDataAssunzione());
                ((Manager)clonata).setRuolo(((Manager)daClonare).getRuolo());
                ((Manager)clonata).setStipendio(((Manager)daClonare).getStipendio(),((Manager)daClonare).getMinManager(),((Manager)daClonare).getMaxManager());
            }
            else {
                if (clonata instanceof Dipendente) {
                    ((Dipendente) clonata).setDataAssunzione(((Dipendente) daClonare).getDataAssunzione());
                    ((Dipendente) clonata).setStipendio(((Dipendente) daClonare).getStipendio(), ((Dipendente) daClonare).getMinDipendente(), ((Dipendente) daClonare).getMaxDipendente());
                }
            }

        }
    public int menuCategoria()
    {
        System.out.println("***SCEGLI CATEGORIA DI PERSONA***");
        System.out.println("1) Stampa Persona");
        System.out.println("2) Stampa Dipendente");
        System.out.println("3) stampa Manager");

        return leggiInt("Fai una scelta: ");

    }



    public void stampaCategoria(HashMap<Integer,Persona> map, String categoria){
            for (Persona p1 : map.values())
            {
                if (p1.getClass().getSimpleName().equals(categoria))
                {
                    System.out.println(p1);
                }
            }
        }
    public void promuoviPersona(Persona vecchia,Persona nuova){
        if (nuova instanceof Manager){
            ((Manager)nuova).setDataAssunzione(leggiDateAssunzione("Inserisci la data di assunzione"));
            ((Manager)nuova).setRuolo(scegliRuolo());
            ((Manager)nuova).setStipendio(leggiStipendioManager("Inserisci lo stipendio: ",((Manager) nuova).getRuolo()),((Manager)nuova).getMinManager(),((Manager)nuova).getMaxManager());
        }
        else {
            if (nuova instanceof Dipendente) {
                ((Dipendente) nuova).setDataAssunzione(leggiDateAssunzione("Inserisci la data di assunzione"));
                ((Dipendente) nuova).setStipendio(leggiStipendioDipendente("Inserisci lo stipendio"),((Dipendente) nuova).getMinDipendente(),((Dipendente) nuova).getMaxDipendente());
            }
        }
    }
    public int stampaMenuPromozionePersona(){

        System.out.println("***SCEGLI PROMOZIONE***");
        System.out.println("1) Dipendente");
        System.out.println("2) Manager");

        return leggiInt("Fai una scelta: ");
    }
    public int stampaMenuPromozioneDipendente(){

        System.out.println("***SCEGLI PROMOZIONE***");
        System.out.println("1) Manager");
        return leggiInt("Fai una scelta: ");
    }
}


