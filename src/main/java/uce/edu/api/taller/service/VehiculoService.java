package uce.edu.api.taller.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.api.taller.model.Vehiculo;
import uce.edu.api.taller.repository.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository rep;

    public void guardar (Vehiculo vehiculo){
        rep.crear(vehiculo);
        System.out.println("El vehiculo se ha creado ");
    }

}
