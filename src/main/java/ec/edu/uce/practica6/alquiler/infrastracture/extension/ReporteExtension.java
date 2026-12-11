package ec.edu.uce.practica6.alquiler.infrastracture.extension;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;

public interface ReporteExtension {
    
    public void generar(Bicicleta bicicleta, String operacion);

}
