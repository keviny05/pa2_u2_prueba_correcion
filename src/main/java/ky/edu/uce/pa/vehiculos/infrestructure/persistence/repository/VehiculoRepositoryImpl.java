package ky.edu.uce.pa.vehiculos.infrestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import ky.edu.uce.pa.vehiculos.domain.model.Vehiculo;
import ky.edu.uce.pa.vehiculos.domain.repository.VehiculoRepository;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements  VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public Vehiculo consultar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    
    }

    @Override
    public void insertar(Vehiculo vehiculo) {

        this.entityManager.persist(vehiculo);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(consultar(id));
    }

    @Override
    public Vehiculo buscarPorPlaca(String placa) {

        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);

        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscarPorPrecioSuperior", Vehiculo.class);
        query.setParameter("precio", precio);

        return query.getResultList();
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {

        CriteriaBuilder myBuilder= this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> myQuery= myBuilder.createQuery(Vehiculo.class);
        Root<Vehiculo> myRoot= myQuery.from(Vehiculo.class);

        List<Predicate> condiciones = new ArrayList<>();
        
        if (marca != null && !marca.isEmpty()) {
            Predicate condicionMarca = myBuilder.equal(myRoot.get("marca"), marca);
            condiciones.add(condicionMarca);
        }
        
        if (modelo != null && !modelo.isEmpty()) {
            Predicate condicionModelo = myBuilder.like(myRoot.get("modelo"), "%" + modelo + "%");
            condiciones.add(condicionModelo);
        }

        if (anioFabricacion != null) {
            Predicate condicionAnioFabricacion = myBuilder.greaterThanOrEqualTo(myRoot.get("anioFabricacion"), anioFabricacion);
            condiciones.add(condicionAnioFabricacion);
        }

        if (precioMaximo != null) {
            Predicate condicionPrecioMaximo = myBuilder.lessThanOrEqualTo(myRoot.get("precio"), precioMaximo);
            condiciones.add(condicionPrecioMaximo);
        }

        myQuery.select(myRoot).where(condiciones);

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();
    }

}
