package com.firma.mitarbeiter_portal;

public class Manager extends Mitarbeiter {
    private double budget;

    public Manager(String name, double monatsGehalt, double budget) {
        super(name, monatsGehalt);
        this.budget = budget;
    }

    public void setBudget(double neuesBudget) {
        if (neuesBudget > 0) {
            this.budget = neuesBudget;
        } else {
            System.out.println("Das eingetragene Budget ist ungültig.");
        }
    }

    public double getBudget() {
        return budget;
    }

    public void ausgabeTaetigen(double betrag) throws BudgetExceededException {
        if (betrag > budget) {
            throw new BudgetExceededException("Du versuchst mehr Budget auszugeben als dir zusteht!");
        }
        else if (betrag < 0) {
            throw new IllegalArgumentException();
        }
        else  {
            setBudget(budget - betrag);
        }
    }

    @Override
    public void gehaltErhoehen() {
        monatsGehalt = monatsGehalt * 1.02;
    }
    @Override
    public String getAufgabenbereich() {
        return "Ich verwalte ein Budget von " + budget + " Euro und leite das Team.";
    }
  ;
    }
