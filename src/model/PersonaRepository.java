package model;

import eccezioni.CodiceFiscaleDuplicatoException;

import java.util.*;

public class PersonaRepository {

	
	private ArrayList<Persona> array =new ArrayList<Persona>();
	//private LinkedList<Persona> array = new LinkedList<Persona>();
    //private HashSet<Persona> array = new HashSet<Persona>();
	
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
	
	public boolean insertPersona(Persona p)
	{
		return array.add(p);
	}
	
	
	public ArrayList<Persona> getArray()
	{
		return array;
	}

//    public LinkedList<Persona> getArray(){
//        return array;
//    }

    public Persona findPersona(String cf) {
        for (Persona persona : array) if (cf.equals(persona.getCodiceFiscale())) return persona;
        return null;
    }

    public void checkCodiceFiscale(String cf) throws CodiceFiscaleDuplicatoException{
        if(findPersona(cf)!=null) throw new CodiceFiscaleDuplicatoException("Codice Fiscale già presente");
    }


    public void removePersona(Persona p){
        array.remove(p);
    }

    public void editPersona(Persona p,Persona p2){

        array.set(array.indexOf(p),p2);
    }

}
