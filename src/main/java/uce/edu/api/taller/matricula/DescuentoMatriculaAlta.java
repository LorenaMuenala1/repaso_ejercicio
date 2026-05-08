package uce.edu.api.taller.matricula;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.taller.model.Vehiculo;

@ApplicationScoped
@Priority(3)
public class DescuentoMatriculaAlta implements CalculadorMatricula {

    @Override
    public Double calcular(Vehiculo vehiculo, Double valorActual) {
        if (valorActual > 2200) {
            System.out.println("Aplicando descuento del 5%");
            Double descuento = valorActual * 0.05;
            return -descuento;
        }

        return 0.0;
    }

}
