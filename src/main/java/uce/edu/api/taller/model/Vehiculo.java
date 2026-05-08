package uce.edu.api.taller.model;

public class Vehiculo {
    private String marca;
    private String placa;
    private String tipo;
    private Double precio;

    public Vehiculo(){

    }
    
    public Vehiculo(String marca, String placa, String tipo, Double precio) {
        this.marca = marca;
        this.placa = placa;
        this.tipo = tipo;
        this.precio = precio;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public Double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    


}
