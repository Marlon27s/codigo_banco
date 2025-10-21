package com.uns;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("bancoBean")
@RequestScoped
public class BancoBean {

    private String clienteId, clave;
    private Cliente cliente;
    private static ClienteBusquedaServicio busquedaServicio = new ClienteBD();

    public String getClienteId() {
        return (clienteId);
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId.trim();
        if (this.clienteId.isEmpty()) {
            this.clienteId = "(Ingrese Id)";
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String showBalance() {
        if (!clave.equals("123")) {
            return ("clave-erronea");
        }
        cliente = busquedaServicio.buscarCliente(clienteId);
        if (cliente == null) {
            return ("cliente-desconocido");
        } else if (cliente.getBalance() < 0) {
            return ("balance-negativo");
        } else if (cliente.getBalance() < 10000) {
            return ("balance-normal");
        } else {
            return ("balance-alto");
        }
    }
}
