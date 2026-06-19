package com.carrocrud.carro_crud.repository;

import com.carrocrud.carro_crud.entity.Carro;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CarroRepository {

    private final Map<Long, Carro> bancoEmMemoria = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public List<Carro> findAll() {
        return bancoEmMemoria.values().stream()
                .sorted(Comparator.comparing(Carro::getId))
                .toList();
    }

    public Optional<Carro> findById(Long id) {
        return Optional.ofNullable(bancoEmMemoria.get(id));
    }

    public Carro save(Carro carro) {
        if (carro.getId() == null) {
            carro.setId(sequence.getAndIncrement());
        }

        bancoEmMemoria.put(carro.getId(), carro);
        return carro;
    }

    public void deleteById(Long id) {
        bancoEmMemoria.remove(id);
    }
}
