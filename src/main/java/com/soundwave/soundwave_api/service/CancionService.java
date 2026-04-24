package com.soundwave.soundwave_api.service;

import com.soundwave.soundwave_api.model.Cancion;
import com.soundwave.soundwave_api.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CancionService {

    @Autowired
    private CancionRepository repo;

    public List<Cancion> listar() {
        return repo.findAll();
    }

    public Cancion guardar(Cancion c) {
        return repo.save(c);
    }

    public Optional<Cancion> buscarPorId(Integer id) {
        return repo.findById(id);
    }

    public Cancion actualizar(Integer id, Cancion datos) {
        datos.setId(id);
        return repo.save(datos);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}