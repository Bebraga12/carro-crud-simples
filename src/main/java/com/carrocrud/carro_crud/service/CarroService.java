package com.carrocrud.carro_crud.service;

import com.carrocrud.carro_crud.entity.Carro;
import com.carrocrud.carro_crud.exception.ResourceNotFoundException;
import com.carrocrud.carro_crud.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    public List<Carro> listarTodos() {
        return carroRepository.findAll();
    }

    public Carro buscarPorId(Long id) {
        return carroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carro com id " + id + " nao encontrado."));
    }

    public Carro criar(Carro carro) {
        carro.setId(null);
        return carroRepository.save(carro);
    }

    public Carro atualizar(Long id, Carro carroAtualizado) {
        Carro carroExistente = buscarPorId(id);
        carroExistente.setMarca(carroAtualizado.getMarca());
        carroExistente.setModelo(carroAtualizado.getModelo());
        carroExistente.setAno(carroAtualizado.getAno());
        carroExistente.setCor(carroAtualizado.getCor());
        return carroRepository.save(carroExistente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        carroRepository.deleteById(id);
    }
}
