package model;

import eccezioni.CodiceFiscaleFormatException;
import eccezioni.DateFormatException;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Persona{
	
	private Integer id;
    private static Integer counter = 1;
	private String nome;
	private String cognome;
	private LocalDate dataNascita;
	private String codiceFiscale;

    public static Integer getCounter() {
        return counter;
    }


    public void setNome(String nome)
	{
		this.nome=nome;
		
		
	}

    public Integer getId() {
        return id;
    }

    public void setId() {
        this.id = counter++;
    }

    public String getNome()
	{
		return nome;
	}


	public String getCognome() {
		return cognome;
	}


	public void setCognome(String cognome) {
		this.cognome = cognome;
	}


    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) throws DateFormatException {
        if(dataNascita == null) throw new DateFormatException("data nascita null");
        if(dataNascita.isAfter(LocalDate.now())) throw new DateFormatException("data nascita futura");
        this.dataNascita = dataNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public int getEta(){
      return Period.between(dataNascita,LocalDate.now()).getYears();
    }

    public void setCodiceFiscale(String codiceFiscale) throws CodiceFiscaleFormatException {
        checkCF(codiceFiscale);
        this.codiceFiscale = codiceFiscale;
    }

    @Override
	public String toString() {
		return " id=" + id + " nome=" + nome + ", cognome=" + cognome +
                ", data di nascita= " + dataNascita.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                 + " età=" + getEta() + ", cf=" + codiceFiscale;
	}
	
	
	public Persona(String nome, String cognome, LocalDate dataNascita, String codiceFiscale) {
		this.nome=nome;
		this.cognome=cognome;
		this.dataNascita=dataNascita;
        this.codiceFiscale=codiceFiscale;
		
	}

    public Persona(Persona p) {
        this.nome=p.getNome();
        this.cognome=p.getCognome();
        this.dataNascita=p.getDataNascita();
        this.codiceFiscale=p.getCodiceFiscale();

    }
	
	public Persona() {
		
	}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return dataNascita == persona.dataNascita && Objects.equals(nome, persona.nome) && Objects.equals(cognome, persona.cognome) && Objects.equals(codiceFiscale, persona.codiceFiscale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cognome, dataNascita, codiceFiscale);
    }

    public static String checkCF(String cf) throws CodiceFiscaleFormatException{
        if(cf.length() < 16) throw new CodiceFiscaleFormatException("Codice inserito troppo corto");
        else if(cf.length() > 16) throw new CodiceFiscaleFormatException("Codice inserito troppo lungo");
        return cf;
    }
}
