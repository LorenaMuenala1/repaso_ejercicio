package uce.edu.api.taller.matricula;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.taller.model.Vehiculo;


@ApplicationScoped
@Priority(1)
public class CalculoVehiculoPesado implements CalculadorMatricula {

    @Override
    public Double calcular(Vehiculo vehiculo,Double valorActual) {
     System.out.println("Vehículo pesado detectado");
        if (vehiculo.getTipo().equalsIgnoreCase("Pesado")) {

            return vehiculo.getPrecio() * 0.25;
        }

        return 0.0;
    }

    
}