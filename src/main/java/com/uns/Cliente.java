package com.uns;

public class Cliente {

    private final String id, nombres, apellidos;
    private final double balance;

    public Cliente(String id, String nombres, String apellidos, double balance) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public double getBalance() {
        return (balance);
    }

    public String getBalanceFormato() {
        String balanceString = String.format("%,.2f", Math.abs(balance));
        return (balanceString);
    }
}
