package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Dipendente extends Persona{

    private Double stipendio;
    private LocalDate dataAssunzione;


    public Double getStipendio() {
        return stipendio;
    }

    public void setStipendio(Double stipendio) {
        this.stipendio = stipendio;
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
        this.dataAssunzione = dataAssunzione;
    }

    public Dipendente() {
        super();

    }

}
