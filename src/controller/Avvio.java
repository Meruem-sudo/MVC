package controller;

import eccezioni.DataAssunzioneException;
import model.*;
import view.View;

import java.util.ArrayList;

public class Avvio {

	public static void main(String[] args) {
		boolean flag=true;
		View v = new View();
		Persona p;
        Dipendente d;
        Manager m;
        Persona p2 = null;
		//PersonaRepository repo=new PersonaRepository();
        PersonaRepositoryHashMap repo = new PersonaRepositoryHashMap();
		do {
			switch (v.menuAvvio()) 
			{
			case 1:
                boolean eta_valida = true;
                p = (v.scegliTipoPersona());
                v.initPersona(p);
                int age = p.getEta();
                String istanza = p.getClass().getSimpleName();
                switch (istanza){
                    case "Persona":
                        if (age<16){
                            eta_valida = false;
                        }
                        break;
                    case "Dipendente", "Manager":
                        if (age<18){
                            eta_valida = false;
                        }
                        break;
                    default:
                        System.out.println("Classe non appartenente a Persona,Dipendete o Manager");
                        break;
            }
            try{
                if (!eta_valida){
                    throw new DataAssunzioneException(" Età non consentita");
                }
            }catch (DataAssunzioneException e){
                System.out.println(e);
            }
                if (repo.duplicatedCf(p.getCodiceFiscale()) && eta_valida)
                {
                    p.setId();
                    repo.insertPersona(p);
                    v.stampaPersona(p);
                }
				break;
			case 2:
				v.stampaHashMap(repo.getMap());
                break;
                case 3:
                    int selector = v.menuRicerca();
                    switch (selector){
                        case 1:
                            Integer id = repo.trovaCfEsistente(v.leggiStringa("Inserisci codice fiscale" +
                                    " da cercare:"));
                            if(id!=null)
                            {
                                v.stampaOggetto(repo.getMap(),id);
                            }
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(v.leggiInt("Inserisci numero chiave:"));
                            if(id!=null)
                            {
                                v.stampaOggetto(repo.getMap(),id);
                            }
                            break;
                        case 3:
                            ArrayList<Integer> list = repo.trovaPersoneStipendio(v.leggiDouble("Inserisci stipendio da cercare:"));
                            if (list!=null){
                                v.stampaStipendio(repo.getMap(),list);
                            }
                            break;
                        default:
                            System.out.println("Non hai inserito un numero corretto");
                            break;
                    }
                    break;
                case 4:
                    selector = v.menuSceltaCfChiave();
                    switch (selector) {
                        case 1:
                            Integer id = repo.trovaCfEsistente(v.leggiStringa("Inserisci codice fiscale" +
                                    " da cercare:"));
                            if (id != null) {
                                repo.eliminaOggetto(id);
                                System.out.println("Cancellazione confermata!");
                            }
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(v.leggiInt("Inserisci numero chiave:"));
                            if (id != null) {
                                repo.eliminaOggetto(id);
                                System.out.println("Cancellazione confermata!");
                            }
                            break;
                        default:
                            break;
                    }
                case 5:
                    Integer id = 0;
                    selector = v.menuSceltaCfChiave();
                    switch (selector) {
                        case 1:
                            id = repo.trovaCfEsistente(v.leggiStringa("Inserisci codice fiscale" +
                                    " da cercare:"));
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(v.leggiInt("Inserisci numero chiave:"));
                            break;
                        default:
                            break;
                    }
                    if (id != null) {
                        //Persona p2 = new Persona(p);
                        p = repo.getPersona(id); //manager
                        p2 = v.istanziaTipoPersona(p);
                        v.clonaPersona(p,p2);//aggiunge i campi rimanenti
                        v.formModifica(p2);
                        if (v.leggiStringa("Conferma modifiche? Si/No").equalsIgnoreCase("Si"))
                        {
                            if (!p.equals(p2))
                            {
                                if (p.getCodiceFiscale().equals(p2.getCodiceFiscale()))
                                {
                                    repo.editPersona(p, p2);
                                    System.out.println("Modifiche confermate");
                                }
                                else{
                                    if (!repo.duplicatedCf(p2.getCodiceFiscale()))
                                    {
                                        repo.editPersona(p, p2);
                                        System.out.println("Modifiche confermate");
                                    }
                                }
                            }else System.out.println("Modifiche annullate");
                        } else System.out.println("Modifiche annullate");
                    }
                    break;
                case 6:
                    String categoria = "";
                    selector = v.menuCategoria();
                    switch (selector){
                        case 1:
                            categoria = "Persona";
                            break;
                        case 2:
                            categoria = "Dipendente";
                            break;
                        case 3:
                            categoria = "Manager";
                            break;
                    }
                    v.stampaCategoria(repo.getMap(),categoria);
                    break;
                case 7:
                    String promozione = "";
                    id = 0;
                    int num = 0;
                    selector = v.menuSceltaCfChiave();
                    switch (selector){
                        case 1:
                            id = repo.trovaCfEsistente(v.leggiStringa("Inserisci codice fiscale" +
                                    " da cercare:"));
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(v.leggiInt("Inserisci numero chiave:"));
                            break;
                        default:
                            System.out.println("bho");
                            break;
                    }
                    System.out.println(id != null);
                    if (id != null) {
                        System.out.println("Entrato in id!=null");
                        p = repo.getPersona(id);
                        categoria = p.getClass().getSimpleName();
                        switch (categoria){
                            case "Persona":
                                 num = v.stampaMenuPromozionePersona();
                                 if (num ==1){
                                     promozione = "Dipendente";
                                 }
                                 else if (num ==2){
                                     promozione = "Manager";
                                 }
                                break;
                            case "Dipendente":
                                num = v.stampaMenuPromozioneDipendente();
                                if (num==1){
                                    promozione = "Manager";
                                }
                                break;
                        }
                        if (promozione.equals("Dipendente")){
                            p2 = new Dipendente(p);
                        }
                        else if (promozione.equals("Manager")){
                            p2 = new Manager(p);
                        }
                        try{
                            if (p2.getEta()>18){
                                System.out.println("Entrato in controllo età");
                                v.promuoviPersona(p,p2);//aggiunge i campi rimanenti
                                repo.editPersona(p, p2);
                        }else throw new DataAssunzioneException("Eta della persona inferiore ai 18 anni");
                        }catch (DataAssunzioneException e){
                            System.out.println(e);
                        }

                    }
                    break;
			default:
                break;
			}
		} while (flag);
	}

}
