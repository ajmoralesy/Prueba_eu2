package ec.edu.uce.practica6.alquiler.infrastracture.extension;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReporteTXT implements ReporteExtension {

    @Override
    public void generar(Bicicleta bicicleta, String operacion) {
        System.out.println("Se ha realizado la operacion: " + operacion + " con la bicicleta: " + bicicleta);
    }

}
