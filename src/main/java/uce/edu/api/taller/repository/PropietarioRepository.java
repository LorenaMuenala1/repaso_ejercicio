package uce.edu.api.taller.repository;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.taller.model.Propietario;

@ApplicationScoped
public class PropietarioRepository {
    private Propietario propietario;

    public void crear(Propietario propietario){
        this.propietario = propietario;

    }

    public Propietario buscar(){
        return this.propietario;
    }
}
