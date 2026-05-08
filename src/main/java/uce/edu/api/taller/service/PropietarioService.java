package uce.edu.api.taller.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.api.taller.model.Propietario;
import uce.edu.api.taller.repository.PropietarioRepository;

@ApplicationScoped
public class PropietarioService {
    @Inject
    private PropietarioRepository pro;

    public void guardar(Propietario propietario){
        pro.crear(propietario);
    }

}
