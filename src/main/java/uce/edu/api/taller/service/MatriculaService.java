package uce.edu.api.taller.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import uce.edu.api.taller.matricula.CalculadorMatricula;
import uce.edu.api.taller.model.Matricula;
import uce.edu.api.taller.model.Propietario;
import uce.edu.api.taller.model.Vehiculo;
import uce.edu.api.taller.repository.PropietarioRepository;
import uce.edu.api.taller.repository.VehiculoRepository;

@ApplicationScoped
public class MatriculaService {
    @Inject
    private VehiculoRepository veh;
    @Inject 
    private PropietarioRepository pro;

    @Inject
    private Instance<CalculadorMatricula> calculadores;

    @Inject
    private Matricula matricula;

    public Matricula generarMatricula(){


        Vehiculo vehiculo =
                veh.buscar();

        Propietario propietario =
                pro.buscar();

        Double total = vehiculo.getPrecio();

        for (CalculadorMatricula calc: calculadores) {
         vehiculo.setPrecio(total);
            total += calc.calcular(vehiculo,total);
        }

        vehiculo.setPrecio(total);

        matricula.setVehiculo(vehiculo);

        matricula.setPropietario(propietario);

        matricula.setValorMatricula(total);

        return matricula;
    }

    
    

}
