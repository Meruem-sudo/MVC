package model;

import eccezioni.DateFormatException;
import eccezioni.StipendioException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Dipendente extends Persona{

    private Double stipendio;
    private LocalDate dataAssunzione;

    public Dipendente(String nome, String cognome, LocalDate dataNascita, String codiceFiscale, double stipendio) {
        super(nome,cognome,dataNascita,codiceFiscale);
        this.stipendio = stipendio;
    }


    public Double getStipendio() {
        return stipendio;
    }

    public void setStipendio(Double stipendio,int min,int max) throws StipendioException {
        if(stipendio < min || stipendio > max) {
                throw new StipendioException ("Range dello stipendio per un dipendente non rispettato: " +
                        " " + min + "-" + max);
            }
        this.stipendio = stipendio;
    }
    public int getMinDipendente(){
        int min = 1200;
        return min;
    }
    public int getMaxDipendente(){
        int max = 1500;
        return max;
    }


    @Override
    public String toString() {
        return super.toString() + " stipendio: " + stipendio + " data di assunzione:"
                + dataAssunzione.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public LocalDate getDataAssunzione() {
        return dataAssunzione;
    }

    public void setDataAssunzione(LocalDate dataAssunzione) {
        if(dataAssunzione == null) throw new DateFormatException("data assunzione null");
        if(dataAssunzione.isAfter(LocalDate.now().plusMonths(3))) throw new DateFormatException("data troppo futura");
        this.dataAssunzione = dataAssunzione;
    }

    public Dipendente() {
        super();

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Dipendente that = (Dipendente) o;
        return Objects.equals(stipendio, that.stipendio) && Objects.equals(dataAssunzione, that.dataAssunzione);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), stipendio, dataAssunzione);
    }

    public Dipendente(Persona p) {
        super(p);
        this.dataAssunzione = getDataAssunzione();
        this.stipendio = getStipendio();
    }
}
