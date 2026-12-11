package ec.edu.uce.practica6.alquiler.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import ec.edu.uce.practica6.alquiler.domain.repository.BicicletaRepository;
import ec.edu.uce.practica6.alquiler.infrastracture.extension.ReporteExtension;
import ec.edu.uce.practica6.alquiler.infrastracture.interceptor.MedirTiempo;
import ec.edu.uce.practica6.alquiler.infrastracture.interceptor.ValidarBicicleta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class BicicletaService {

    @Inject
    private BicicletaRepository bicicletaRepository;

    @ValidarBicicleta
    public void guardar(Bicicleta bicicleta) {
        this.bicicletaRepository.create(bicicleta);
    }

    @MedirTiempo
    public Optional<Bicicleta> buscarPorCodigo(String codigo) {
        return this.bicicletaRepository.readByCodigo(codigo);
    }

    @MedirTiempo
    public List<Bicicleta> buscarMayorTarifa(Double tarifa) {
        return this.bicicletaRepository.readGreaterThan(tarifa);

    }

    @MedirTiempo
    public Optional<Bicicleta> buscarPorModelo(String modelo) {
        return this.bicicletaRepository.readByModelo(modelo);
    }

    @MedirTiempo
    public List<Bicicleta> buscarMenorTarifa(Double tarifa) {
        return this.bicicletaRepository.readMin(tarifa);
    }

    @MedirTiempo
    public Optional<Bicicleta> buscarPorCodigoNamed(String codigo) {
        return this.bicicletaRepository.readByCodigoNamed(codigo);
    }

    @MedirTiempo
    public List<Bicicleta> ListarEmpiezaE(String modelo) {
        return this.bicicletaRepository.readAllE(modelo);
    }

    @MedirTiempo
    public Optional<Bicicleta> buscarPorModeloNative(String modelo) {
        return this.bicicletaRepository.readByModeloNative(modelo);
    }

    @MedirTiempo
    public List<Bicicleta> buscarMayorTarifaNative(Double tarifa) {
        return this.bicicletaRepository.readGreaterThanNative(tarifa);
    }

    @MedirTiempo
    public Optional<Bicicleta> buscarPorCodigoCriteria(String codigo) {
        return this.bicicletaRepository.readByCodigoCriteria(codigo);
    }

    @MedirTiempo
    public List<Bicicleta> buscarFiltro(Double minimo, Double maximo) {
        return this.bicicletaRepository.readFiltro(minimo, maximo);
    }

    public void notificar(Bicicleta bicicleta, String operacion,
            ReporteExtension extension) {

        extension.generar(bicicleta, operacion);
    }
}
