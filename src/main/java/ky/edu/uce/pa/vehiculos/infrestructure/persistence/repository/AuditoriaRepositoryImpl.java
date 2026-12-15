package ky.edu.uce.pa.vehiculos.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import ky.edu.uce.pa.vehiculos.domain.model.Auditoria;
import ky.edu.uce.pa.vehiculos.domain.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }

}
