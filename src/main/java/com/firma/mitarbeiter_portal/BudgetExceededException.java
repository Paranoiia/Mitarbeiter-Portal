package com.firma.mitarbeiter_portal;

public class BudgetExceededException extends Exception {
    public BudgetExceededException(String nachricht) {
        super(nachricht);
    }
}
