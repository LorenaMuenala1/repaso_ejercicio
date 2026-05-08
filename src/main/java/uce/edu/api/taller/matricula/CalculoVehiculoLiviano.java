package uce.edu.api.taller.matricula;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.taller.model.Vehiculo;

@ApplicationScoped
@Priority(2)
public class CalculoVehiculoLiviano implements CalculadorMatricula{

    @Override
    public Double calcular(Vehiculo vehiculo, Double valorActual) {

        if (vehiculo.getTipo().equalsIgnoreCase("liviano")) {

            System.out.println(
                    "Vehículo liviano detectado"
            );

            return vehiculo.getPrecio() * 0.20;
        }

        return 0.0;
    }
}


