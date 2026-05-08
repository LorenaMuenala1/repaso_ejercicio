package uce.edu.api.taller.model;

import jakarta.enterprise.context.Dependent;

@Dependent
public class Matricula {
    private String fechaMatricula;
    private Double valorMatricula;
    private Propietario propietario;
    private Vehiculo vehiculo;

    public Matricula(){

    }
    

    public Matricula(String fechaMatricula, Double valorMatricula, Propietario propietario, Vehiculo vehiculo) {
        this.fechaMatricula = fechaMatricula;
        this.valorMatricula = valorMatricula;
        this.propietario = propietario;
        this.vehiculo = vehiculo;
    }


    public String getFechaMatricula() {
        return fechaMatricula;
    }

    public void setFechaMatricula(String fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }

    public Double getValorMatricula() {
        return valorMatricula;
    }

    public void setValorMatricula(Double valorMatricula) {
        this.valorMatricula = valorMatricula;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    

    



}
