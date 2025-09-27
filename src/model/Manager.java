package model;

import eccezioni.StipendioException;
import util.ruoloManager;

import java.time.LocalDate;
import java.util.Objects;

public class Manager extends Dipendente{
    private String ruolo;

    public String getRuolo() {
        return ruolo;
    }

    @Override
    public String toString() {
        return super.toString() + " ruolo: " + ruolo;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    @Override
    public void setStipendio(Double stipendio,int min, int max) throws StipendioException {

        if (stipendio<min || stipendio>max) throw new StipendioException("" +
                    " Stipendio del Project manager non compreso tra i " + min + " e i " +
                max);

        super.setStipendio(stipendio,min,max);
    }
    public int getMinManager(){
        int min;
        if (ruolo.equals(ruoloManager.PROJECT_MANAGER.toString())) {
            min = 1500;

        }
        else if (ruolo.equals(ruoloManager.TEAM_LEADER.toString())) {
            min = 1700;

        }
        else{
            min = 1900;

        }
        return min;
    }
    public int getMaxManager(){
        int max;
        if (ruolo.equals(ruoloManager.PROJECT_MANAGER.toString())) {
            max = 1700;
        }
        else if (ruolo.equals(ruoloManager.TEAM_LEADER.toString())) {
            max = 1900;
        }
        else{
            max = 2000;
        }
        return max;
    }
    public Manager(){

    }
    public Manager(Persona p){
        super(p);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Manager manager = (Manager) o;
        return Objects.equals(ruolo, manager.ruolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), ruolo);
    }

    public Manager(String nome, String cognome, LocalDate  eta, String cf, double stipendio, String ruolo){
        super(nome, cognome,eta,cf,stipendio);
        this.ruolo = ruolo;


    }
}
