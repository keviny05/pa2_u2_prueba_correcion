package ky.edu.uce.pa.vehiculos.application;

import java.util.List;

import jakarta.inject.Inject;
import ky.edu.uce.pa.vehiculos.domain.model.Vehiculo;
import ky.edu.uce.pa.vehiculos.domain.repository.VehiculoRepository;

public class VehiculoServices {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public void insertar(Vehiculo vehiculo) {
        vehiculoRepository.insertar(vehiculo);
    }

    public void actualizar(Vehiculo vehiculo) {
        vehiculoRepository.actualizar(vehiculo);
    }

    public void eliminar(Integer id) {
        vehiculoRepository.eliminar(id);
    }

    public Vehiculo consultar(Integer id) {
        return vehiculoRepository.consultar(id);
    }

    public Vehiculo buscarPorPlaca(String placa) {
        return vehiculoRepository.buscarPorPlaca(placa);
    }

    public List<Vehiculo> buscarPorPrecio(Double precio) {
        return vehiculoRepository.buscarPorPrecio(precio);
    }

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        return vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMaximo);
    }


}
