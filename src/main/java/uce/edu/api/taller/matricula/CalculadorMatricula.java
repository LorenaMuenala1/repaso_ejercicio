package uce.edu.api.taller.matricula;

import uce.edu.api.taller.model.Vehiculo;

public interface CalculadorMatricula {
    Double calcular(Vehiculo vehiculo, Double valorActual);
}
