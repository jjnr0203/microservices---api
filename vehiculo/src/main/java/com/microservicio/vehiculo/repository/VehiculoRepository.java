package com.microservicio.vehiculo.repository;

import com.microservicio.vehiculo.model.Vehiculo;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class VehiculoRepository {

    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Vehiculo> findAll() {
        return new ArrayList<>(vehiculos);
    }

    public Optional<Vehiculo> findById(Long id) {
        return vehiculos.stream().filter(v -> v.getId().equals(id)).findFirst();
    }

    public List<Vehiculo> findByClienteId(Long clienteId) {
        return vehiculos.stream()
                .filter(v -> v.getClienteId().equals(clienteId))
                .collect(Collectors.toList());
    }

    public Vehiculo save(Vehiculo vehiculo) {
        if (vehiculo.getId() == null) {
            vehiculo.setId(idCounter.getAndIncrement());
            vehiculos.add(vehiculo);
        } else {
            findById(vehiculo.getId()).ifPresent(existing ->
                vehiculos.set(vehiculos.indexOf(existing), vehiculo));
        }
        return vehiculo;
    }

    public boolean deleteById(Long id) {
        return vehiculos.removeIf(v -> v.getId().equals(id));
    }
}
