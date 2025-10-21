package com.uns;

import java.util.*;

public class ClienteBD implements ClienteBusquedaServicio {

    private Map<String, Cliente> clientes;

    public ClienteBD() {
        clientes = new HashMap<>();
        addCliente(new Cliente("id001", "Miguel",
                "Arias", -3456.78));
        addCliente(new Cliente("id002", "Veronica",
                "Perez", 1234.56));
        addCliente(new Cliente("id003", "Luisa",
                "Ardiles", 987654.32));
    }

    @Override
    public Cliente buscarCliente(String id) {
        if (id != null) {
            return (clientes.get(id.toLowerCase()));
        } else {
            return (null);
        }
    }

    private void addCliente(Cliente cliente) {
        clientes.put(cliente.getId(), cliente);
    }
}
