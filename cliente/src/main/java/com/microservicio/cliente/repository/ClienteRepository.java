package com.microservicio.cliente.repository;

import com.microservicio.cliente.model.Cliente;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ClienteRepository {

    private final List<Cliente> clientes = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Cliente> findAll() {
        return new ArrayList<>(clientes);
    }

    public Optional<Cliente> findById(Long id) {
        return clientes.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Cliente save(Cliente cliente) {
        if (cliente.getId() == null) {
            cliente.setId(idCounter.getAndIncrement());
            clientes.add(cliente);
        } else {
            findById(cliente.getId()).ifPresent(existing ->
                clientes.set(clientes.indexOf(existing), cliente));
        }
        return cliente;
    }

    public boolean deleteById(Long id) {
        return clientes.removeIf(c -> c.getId().equals(id));
    }
}
