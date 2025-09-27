package model;

import eccezioni.ChiaveException;
import eccezioni.CodiceFiscaleDuplicatoException;
import eccezioni.StipendioException;

import java.util.*;

public class PersonaRepositoryHashMap implements Icrud {


    //private ArrayList<Persona> array =new ArrayList<Persona>();
    //private LinkedList<Persona> array = new LinkedList<Persona>();
    //private HashSet<Persona> array = new HashSet<Persona>();
    HashMap<Integer, Persona> map = new HashMap<Integer, Persona>();
    //CRUD

	/*
	public void test(Persona p)
	{
		//CREATE
		array.add(p);


		array.contains(p);
		array.indexOf(p);
		array.get(0);


		array.remove(p);


		array.set(0, p);




	}
	*/

    public void insertPersona(Persona p) {
        map.put(p.getId(), p);
    }

    public HashMap<Integer, Persona> getMap() {
        return map;
    }

    @Override
    public Persona getPersona(Integer id) {
        return map.get(id);
    }
    /*
    public void checkCodiceFiscale(String cf) throws CodiceFiscaleDuplicatoException{
        if(findPersona(findPersonaFromCf(cf))!=null) throw new CodiceFiscaleDuplicatoException("Codice Fiscale già presente");
    }*/

    public boolean duplicatedCf(String cF) {
        boolean flag = true;
        try {
            for (Persona p : map.values()) {
                if (p.getCodiceFiscale().equals(cF.toUpperCase())) {
                    flag = false;
                    throw new CodiceFiscaleDuplicatoException("Codice fiscale già esistente");
                }
            }
        } catch (CodiceFiscaleDuplicatoException e) {
            System.out.println(e);
        }
        return flag;
    }

    public Integer trovaCfEsistente(String cF) {
        try {
            for (Persona p : map.values()) {
                if (p.getCodiceFiscale().equals(cF.toUpperCase())) {
                    return p.getId();
                }
            }
            throw new CodiceFiscaleDuplicatoException("Codice fiscale inserito non esistente");
        } catch (CodiceFiscaleDuplicatoException e) {
            System.out.println(e);
        }
        return null;
    }

    public Integer trovaChiaveEsistente(Integer num) {
        try {
            for (Persona p : map.values()) {
                if (p.getId().equals(num)) {
                    return p.getId();
                }
            }
            throw new ChiaveException("Chiave inserita non esistente");
        } catch (ChiaveException e) {
            System.out.println(e);
        }
        return null;

    }

    public ArrayList<Integer> trovaPersoneStipendio(Double num) {
        int count = 0;
        ArrayList<Integer> list = new ArrayList<>();
        try {
            for (Persona p : map.values()) {
                if (p instanceof Dipendente){
                    Double stipendio =  ((Dipendente) p).getStipendio();
                    if (stipendio != null && stipendio >= num) {
                        list.add(p.getId());
                        count++;
                    }
                }
            }
            if (count != 0) return list;
            else throw new StipendioException("Nessuna persona ha uno stipendio pari o " +
                    "superiore.");
        } catch (StipendioException e) {
            System.out.println(e);
            return null;
        }
    }

    public void eliminaOggetto(Integer id)
    {
            map.remove(id);
    }
    public void editPersona(Persona daEliminare, Persona nuova){

        map.remove(findIdfromPersona(daEliminare));
        nuova.setId();
        insertPersona(nuova);
    }
    public Integer findIdfromPersona(Persona p){
        for (Map.Entry<Integer, Persona> entry : map.entrySet()){
            Integer key = entry.getKey();
            Persona p2= entry.getValue();
            if (p2.equals(p)){
                return key;
            }
        }
        return null;
    }

}
