package com.firma.mitarbeiter_portal;

public abstract class Mitarbeiter {
    // 1. Attribute (Was "hat" ein Mitarbeiter?)
    protected String name;
    protected double monatsGehalt;


    // 2. Der Konstruktor (Wie wird ein Mitarbeiter erschaffen?)
    public Mitarbeiter(String nameDerPerson, double gehaltDerPerson) {
        this.name = nameDerPerson;
        this.monatsGehalt = gehaltDerPerson;
    }

    // 3. Methoden (Was "kann" ein Mitarbeiter?)
    public void sagHallo() {
        System.out.println("Hallo, ich bin " + name + " und verdiene " + monatsGehalt + " Euro.");
    }

    public void gehaltErhoehen() {
        monatsGehalt = monatsGehalt * 1.05;
    }
    public abstract String getAufgabenbereich();

    public void berechneJahresgehalt() {
        System.out.println("Das Jahresgehalt von: " + name + " beträgt: " + monatsGehalt * 12);
    }
    //Setter
    public void setMonatsGehalt(double neuesGehalt) {
        if (neuesGehalt > 0) {
            this.monatsGehalt = neuesGehalt;
        } else {
            throw new IllegalArgumentException("Gehalt darf nicht negativ sein!");
        }
    }

    public void setName(String name) {
        if (name != null) {
            this.name = name;
        }
        else{
            System.out.println("Fehler: Ungültige Eingabe!");
        }
    }

    //Getter
    public String getName() {
        return this.name;
    }
    public double getMonatsGehalt() {
        return this.monatsGehalt;
    }



}
