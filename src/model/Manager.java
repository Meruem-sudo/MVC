package model;

import util.ruoloManager;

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


    public Manager(){

    }
}
