package controller;

import eccezioni.DataAssunzioneException;
import eccezioni.PromozioneManagerException;
import model.*;
import view.View;

import java.util.ArrayList;

public class Avvio {

    public static void main(String[] args) {
        boolean flag = true;
        View v = new View();
        Persona p;
        Persona p2 = null;
        PersonaRepositoryHashMap repo = new PersonaRepositoryHashMap();

        do {
            switch (v.menuAvvio()) {
                case 1: { //INSERIMENTO
                    boolean eta_valida = true;
                    p = v.scegliTipoPersona();
                    v.initPersona(p);
                    int age = p.getEta();
                    String istanza = p.getClass().getSimpleName();

                    switch (istanza) {
                        case "Persona":
                            if (age < 16) {
                                eta_valida = false;
                            }
                            break;
                        case "Dipendente":
                        case "Manager":
                            if (age < 18) {
                                eta_valida = false;
                            }
                            break;
                        default:
                            System.out.println("Classe non appartenente a Persona, Dipendente o Manager");
                            break;
                    }

                    try {
                        if (!eta_valida) {
                            throw new DataAssunzioneException("Età non consentita");
                        }
                    } catch (DataAssunzioneException e) {
                        System.out.println(e);
                    }

                    if (repo.duplicatedCf(p.getCodiceFiscale()) && eta_valida) {
                        p.setId();
                        repo.insertPersona(p);
                        v.stampaPersona(p);
                    }
                    break;
                }

                case 2: { //STAMPA ALL
                    v.stampaHashMap(repo.getMap());
                    break;
                }

                case 3: { //RICERCA PER CF O KEY O STIPENDIO
                    int selector = v.menuRicerca();
                    switch (selector) {
                        case 1: {
                            Integer id = repo.trovaCfEsistente(
                                    v.leggiStringa("Inserisci codice fiscale da cercare:")
                            );
                            if (id != null) {
                                v.stampaOggetto(repo.getMap(), id);
                            }
                            break;
                        }
                        case 2: {
                            Integer id = repo.trovaChiaveEsistente(
                                    v.leggiInt("Inserisci numero chiave:")
                            );
                            if (id != null) {
                                v.stampaOggetto(repo.getMap(), id);
                            }
                            break;
                        }
                        case 3: {
                            ArrayList<Integer> list = repo.trovaPersoneStipendio(
                                    v.leggiDouble("Inserisci stipendio da cercare:")
                            );
                            if (list != null) {
                                v.stampaStipendio(repo.getMap(), list);
                            }
                            break;
                        }
                        default:
                            System.out.println("Non hai inserito un numero corretto");
                            break;
                    }
                    break;
                }

                case 4: { //ELIMINAZIONE
                    int selector = v.menuSceltaCfChiaveCancellazione();
                    switch (selector) {
                        case 1: {
                            Integer id = repo.trovaCfEsistente(
                                    v.leggiStringa("Inserisci codice fiscale da cercare:")
                            );
                            if (id != null) {
                                repo.eliminaOggetto(id);
                                System.out.println("Cancellazione confermata!");
                            }
                            break;
                        }
                        case 2: {
                            Integer id = repo.trovaChiaveEsistente(
                                    v.leggiInt("Inserisci numero chiave:")
                            );
                            if (id != null) {
                                repo.eliminaOggetto(id);
                                System.out.println("Cancellazione confermata!");
                            }
                            break;
                        }
                        default:
                            break;
                    }
                    break;
                }

                case 5: {
                    Integer id = null;
                    int selector = v.menuSceltaCfChiaveModifica();

                    switch (selector) {
                        case 1:
                            id = repo.trovaCfEsistente(
                                    v.leggiStringa("Inserisci codice fiscale da cercare:")
                            );
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(
                                    v.leggiInt("Inserisci numero chiave:")
                            );
                            break;
                        default:
                            break;
                    }

                    if (id != null) {
                        p = repo.getPersona(id);
                        p2 = v.istanziaTipoPersona(p);
                        p2.setId();
                        v.clonaPersona(p, p2);
                        v.formModifica(p2);

                        if (v.leggiStringa("Conferma modifiche? Si/No")
                                .equalsIgnoreCase("Si")) {
                            if (!p.equals(p2)) {
                                if (p.getCodiceFiscale().equals(p2.getCodiceFiscale())) {
                                    repo.editPersona(p, p2);
                                    System.out.println("Modifiche confermate");
                                } else {
                                    if (!repo.duplicatedCf(p2.getCodiceFiscale())) {
                                        repo.editPersona(p, p2);
                                        System.out.println("Modifiche confermate");
                                    }
                                }
                            } else {
                                System.out.println("Modifiche annullate");
                            }
                        } else {
                            System.out.println("Modifiche annullate");
                        }
                    }
                    break;
                }

                case 6: { //STAMPA PER CATEGORIA
                    String categoria = "";
                    int selector = v.menuCategoria();

                    switch (selector) {
                        case 1:
                            categoria = "Persona";
                            break;
                        case 2:
                            categoria = "Dipendente";
                            break;
                        case 3:
                            categoria = "Manager";
                            break;
                        default:
                            break;
                    }
                    v.stampaCategoria(repo.getMap(), categoria);
                    break;
                }

                case 7: { //PROMOZIONE
                    String promozione = "";
                    Integer id = null;
                    int selector = v.menuSceltaCfChiavePromozione();

                    switch (selector) {
                        case 1:
                            id = repo.trovaCfEsistente(
                                    v.leggiStringa("Inserisci codice fiscale da cercare:")
                            );
                            break;
                        case 2:
                            id = repo.trovaChiaveEsistente(
                                    v.leggiInt("Inserisci numero chiave:")
                            );
                            break;
                        default:
                            System.out.println("Errore nella selezione");
                            break;
                    }

                    if (id != null) {
                        p = repo.getPersona(id);
                        String categoria = p.getClass().getSimpleName();
                        try{
                            if (categoria.equals("Manager")){
                                throw new PromozioneManagerException("Il manager non può ricevere promozioni");
                            }
                            else{
                                int num;
                                switch (categoria) {
                                    case "Persona":
                                        num = v.stampaMenuPromozionePersona();
                                        if (num == 1) {
                                            promozione = "Dipendente";
                                        } else if (num == 2) {
                                            promozione = "Manager";
                                        }
                                        break;
                                    case "Dipendente":
                                        num = v.stampaMenuPromozioneDipendente();
                                        if (num == 1) {
                                            promozione = "Manager";
                                        }
                                        break;

                                }
                                if (promozione.equals("Dipendente")) {
                                    p2 = new Dipendente(p);
                                } else if (promozione.equals("Manager")) {
                                    p2 = new Manager(p);
                                }

                                try {
                                    if (p2.getEta() > 18 ) {
                                        v.promuoviPersona(p, p2);
                                        repo.editPersona(p, p2);
                                    } else {
                                        throw new DataAssunzioneException(
                                                "Età della persona inferiore ai 18 anni"
                                        );
                                    }
                                } catch (DataAssunzioneException e) {
                                    System.out.println(e);
                                }
                        }

                        }catch (PromozioneManagerException e){
                            System.out.println(e);
                        }
                        break;
                    }
                        }


                default:
                    break;
            }
        } while (flag);
    }
}
