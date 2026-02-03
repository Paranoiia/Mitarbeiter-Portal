package com.firma.mitarbeiter_portal;

public class Entwickler extends Mitarbeiter {
    private String progSprache;

    public Entwickler(String name, double monatsGehalt, String progSprache) {
        super(name, monatsGehalt);
        this.progSprache = progSprache;
    }

    public void setprogSprache(String neueprogSprache) {
        if (neueprogSprache != null) {
            this.progSprache = neueprogSprache;
        } else {
            System.out.println("Der angegebene Wert ist keine Programmiersprache.");
        }
    }
    public String getprogSprache() {
        return progSprache;
    }
    @Override
    public String getAufgabenbereich(){
        return "Ich Schreibe Code in " + progSprache + ".";
    }
    }

