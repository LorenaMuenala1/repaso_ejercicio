package uce.edu.api.taller.repository;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.taller.model.Vehiculo;

@ApplicationScoped
public class VehiculoRepository {

    private Vehiculo vehiculo;

    public void crear(Vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    public Vehiculo buscar(){
        return this.vehiculo;
    }

}
