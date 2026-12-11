package ec.edu.uce.practica6.alquiler.infrastracture.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.practica6.alquiler.domain.model.Bicicleta;
import ec.edu.uce.practica6.alquiler.domain.repository.BicicletaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class BicicletaRepositoryImpl implements BicicletaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Bicicleta bicicleta) {
        this.entityManager.persist(bicicleta);
    }

    @Override
    public Optional<Bicicleta> readByCodigo(String codigo) {
        TypedQuery<Bicicleta> mQuery = this.entityManager
                .createQuery("SELECT b FROM Bicicleta b WHERE b.codigo = :codigo", Bicicleta.class);
        mQuery.setParameter("codigo", codigo);
        Bicicleta bicicleta = null;
        if (!mQuery.getResultList().isEmpty()) {
            bicicleta = mQuery.getResultList().get(0);
        }
        return Optional.ofNullable(bicicleta);
    }

    @Override
    public List<Bicicleta> readGreaterThan(Double tarifa) {
        TypedQuery<Bicicleta> mQuery = this.entityManager
                .createQuery("SELECT b FROM Bicicleta b WHERE b.tarifa > :tarifa", Bicicleta.class);
        mQuery.setParameter("tarifa", tarifa);
        return mQuery.getResultList();
    }

    @Override
    public Optional<Bicicleta> readByModelo(String modelo) {
        Query miQuery = this.entityManager.createNativeQuery("SELECT * FROM bicicletas WHERE bic_modelo = :modelo",
                Bicicleta.class);
        miQuery.setParameter("modelo", modelo);
        Bicicleta bicicleta = null;
        if (!miQuery.getResultList().isEmpty()) {
            bicicleta = (Bicicleta) miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(bicicleta);
    }

    @Override
    public List<Bicicleta> readMin(Double tarifa) {
        Query miQuery = this.entityManager.createNativeQuery("SELECT * FROM bicicletas WHERE bic_tarifa <= :tarifa",
                Bicicleta.class);
        miQuery.setParameter("tarifa", tarifa);
        return miQuery.getResultList();
    }

    @Override
    public Optional<Bicicleta> readByCodigoNamed(String codigo) {
        TypedQuery<Bicicleta> miQuery = this.entityManager.createNamedQuery("Bicicleta.readByCodigoNamed",
                Bicicleta.class);
        miQuery.setParameter("codigo", codigo);
        Bicicleta bicicleta = null;
        if (!miQuery.getResultList().isEmpty()) {
            bicicleta = (Bicicleta) miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(bicicleta);
    }

    @Override
    public List<Bicicleta> readAllE(String modelo) {
        TypedQuery<Bicicleta> miQuery = this.entityManager.createNamedQuery("Bicicleta.readAllE", Bicicleta.class);
        miQuery.setParameter("modelo", modelo + "%");
        return miQuery.getResultList();
    }

    @Override
    public Optional<Bicicleta> readByModeloNative(String modelo) {
        Query miQuery = this.entityManager.createNamedQuery("Bicicleta.readByModeloNative", Bicicleta.class);
        miQuery.setParameter("modelo", modelo);
        Bicicleta bicicleta = null;
        if (!miQuery.getResultList().isEmpty()) {
            bicicleta = (Bicicleta) miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(bicicleta);
    }

    @Override
    public List<Bicicleta> readGreaterThanNative(Double tarifa) {
        Query miQuery = this.entityManager.createNamedQuery("Bicicleta.readGreaterThanNative", Bicicleta.class);
        miQuery.setParameter("tarifa", tarifa);
        return miQuery.getResultList();
    }

    @Override
    public Optional<Bicicleta> readByCodigoCriteria(String codigo) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Bicicleta> query = builder.createQuery(Bicicleta.class);
        Root<Bicicleta> entidad = query.from(Bicicleta.class);

        Predicate condicion = builder.equal(entidad.get("codigo"), codigo);
        query.select(entidad).where(condicion);
        TypedQuery<Bicicleta> miQuery = this.entityManager.createQuery(query);
        Bicicleta bicicleta = null;
        if (!miQuery.getResultList().isEmpty()) {
            bicicleta = (Bicicleta) miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(bicicleta);
    }


    @Override
    public List<Bicicleta> readFiltro(Double minimo, Double maximo) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Bicicleta> query = builder.createQuery(Bicicleta.class);
        Root<Bicicleta> entidad = query.from(Bicicleta.class);

        List<Predicate> condiciones = new ArrayList<>();
        if(minimo != null) {
            Predicate condicionMinima = builder.greaterThanOrEqualTo(entidad.get("tarifa"), minimo);
            condiciones.add(condicionMinima);}
        if(maximo != null) {
            Predicate condicionMaxima = builder.lessThanOrEqualTo(entidad.get("tarifa"), maximo);
            condiciones.add(condicionMaxima);
        }
        query.select(entidad).where(condiciones);
        TypedQuery<Bicicleta> miQuery = this.entityManager.createQuery(query);
        return miQuery.getResultList();
    }

}
