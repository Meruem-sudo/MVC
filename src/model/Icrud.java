package model;

import java.util.ArrayList;
import java.util.HashMap;

public interface Icrud {

    //dichiarazioni dei metodi per operazioni di crud
    public void insertPersona(Persona p);
    public HashMap<Integer, Persona> getMap();
    public Persona getPersona(Integer id);
    public boolean duplicatedCf(String cF);
    public Integer trovaCfEsistente(String cF);
    public Integer trovaChiaveEsistente(Integer num);
    public ArrayList<Integer> trovaPersoneStipendio(Double num);
    public void eliminaOggetto(Integer id);
    public void editPersona(Persona daEliminare, Persona nuova);
    public Integer findIdfromPersona(Persona p);

}
