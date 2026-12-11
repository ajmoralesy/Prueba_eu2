package ec.edu.uce.practica6.alquiler.infrastracture.persistence.repository;

import ec.edu.uce.practica6.alquiler.domain.model.Auditoria;
import ec.edu.uce.practica6.alquiler.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository{
    @Inject
    private EntityManager entityManager;
    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }


}
