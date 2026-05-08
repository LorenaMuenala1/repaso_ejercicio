package uce.edu.api.taller;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;
import uce.edu.api.taller.model.Propietario;
import uce.edu.api.taller.model.Vehiculo;
import uce.edu.api.taller.service.MatriculaService;
import uce.edu.api.taller.service.PropietarioService;
import uce.edu.api.taller.service.VehiculoService;


public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class,args);
    }

    public static class App implements QuarkusApplication{
  @Inject
        VehiculoService vehiculoService;

        @Inject
        PropietarioService propietarioService;

        @Inject
        MatriculaService matriculaService;

        @Override
        public int run (String... args)throws Exception{

            System.out.println( "Inicio sistema" );

            Vehiculo vehiculo =
                    new Vehiculo(
                            "Toyota",
                            "ABC-123",
                            "pesado",
                            15000.0
                    );

            vehiculoService.guardar(
                    vehiculo
            );

            Propietario propietario =
                    new Propietario(
                            "Maria",
                            "Lopez",
                            "17234567",
                            "F"
                    );

            propietarioService.guardar(
                    propietario
            );

            Double valor =
                    matriculaService
                    .generarMatricula()
                    .getValorMatricula();

            System.out.println("\nValor matrícula: "
                    + valor
            );


            return 0;
        }
    }
}
