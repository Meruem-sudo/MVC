package controller;

import eccezioni.CodiceFiscaleDuplicatoException;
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
		//PersonaRepository repo=new PersonaRepository();
        PersonaRepositoryHashMap repo = new PersonaRepositoryHashMap();
		do {
			switch (v.menuAvvio()) 
			{
			case 1:
                //sottomenu per scegliere quale oggetto istanziare
				//Inserimento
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
                /*} catch (CodiceFiscaleDuplicatoException e) {
                    System.out.println(e.getMessage());
                    System.out.println("INSERIMENTO ANNULLATO");
                }

                 */
//                    if(repo.findPersona(p.getCodiceFiscale()) == null){
//                    v.stampaPersona(p);
//                    repo.insertPersona(p);
//                }else  System.out.println("Codice fiscale già esistente, INSERIMENTO ANNULLATO");
				break;
			case 2:
				//Stampa valore chiave e poi valore stampa della Persona o manager o dipendente
				//1-1 Mario Rossi ...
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

                /*
                    //Stampa tramite CF
                    try {
                        p = repo.findPersona(Persona.checkCF(v.leggiStringa("Inserisci codice fiscale da trovare:").toUpperCase()));
                        if (p != null) v.stampaPersona(p);
                        else System.out.println("Persona non trovata");
                    }catch (CodiceFiscaleFormatException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                    */
                case 4:
                    selector = v.menuEliminazione();
                    switch (selector) {
                        case 1:
                            Integer id = repo.trovaCfEsistente(v.leggiStringa("Inserisci codice fiscale" +
                                    " da cercare:"));
                            if (id != null) {
                                repo.eliminaOggetto(id);
                            }
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(v.leggiInt("Inserisci numero chiave:"));
                            if (id != null) {
                                repo.eliminaOggetto(id);
                            }
                            break;
                        default:
                            break;
                    }
                    //elimina tramite CF

                    /*try {
                        p = repo.findPersona(Persona.checkCF(v.leggiStringa("Inserisci codice fiscale da eliminare:").toUpperCase()));
                        if(p != null) {

                        repo.removePersona(p);
                        System.out.println("Persona eliminata");
                    }
                    else  System.out.println("Persona non presente");
                    }catch (CodiceFiscaleFormatException e) {
                        System.out.println(e.getMessage());
                    }
				break;

                case 5:
                    //cerca cf
                    //se esiste modifica i campi tramite input utente
                    try {
                        p = repo.findPersona(Persona.checkCF(v.leggiStringa("Inserisci codice fiscale della persona da modificare:").toUpperCase()));
                        if (p != null) {
                            Persona p2 = new Persona(p);
                            v.formModifica(p2);
                            if (v.leggiStringa("Conferma modifiche? Si/No").equalsIgnoreCase("Si")) {
                                if (!p.equals(p2) && repo.findPersona(p2.getCodiceFiscale()) != null) {
                                    repo.editPersona(p, p2);
                                    System.out.println("Modifiche confermate");
                                } else System.out.println("Modifiche annullate");
                            }
                        } else System.out.println("Modifiche annullate");
                    }catch (CodiceFiscaleFormatException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
			case 0: 
				//ESCI
				flag=false;
				break;
            */
			default:
                break;
			}
		} while (flag);
	}

}
