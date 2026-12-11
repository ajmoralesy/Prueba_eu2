package ec.edu.uce.practica6.alquiler.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import ec.edu.uce.practica6.alquiler.infrastracture.interceptor.ValidarBicicleta;

public interface BicicletaRepository {

    
    public void create(Bicicleta bicicleta);

    //JPQL
    public Optional<Bicicleta> readByCodigo(String codigo);

    public List<Bicicleta> readGreaterThan(Double tarifa);

    //Native Query
    public Optional<Bicicleta> readByModelo(String modelo);

    public List<Bicicleta> readMin(Double tarifa);

    //Named Query
    public Optional<Bicicleta> readByCodigoNamed(String codigo);

    public List<Bicicleta> readAllE(String modelo);

    //Named Native Query
    public Optional<Bicicleta> readByModeloNative(String modelo);

    public List<Bicicleta> readGreaterThanNative(Double tarifa);

    //Criteria
    public Optional<Bicicleta> readByCodigoCriteria(String codigo);

    public List<Bicicleta> readFiltro(Double minimo, Double maximo);
}


