package ky.edu.uce.pa.vehiculos.domain.repository;

import java.util.List;

import ky.edu.uce.pa.vehiculos.domain.model.Vehiculo;

public interface VehiculoRepository {
    public Vehiculo consultar(Integer id);

    public void insertar(Vehiculo vehiculo);

    public void actualizar(Vehiculo vehiculo);

    public void eliminar(Integer id);

    public Vehiculo buscarPorPlaca(String placa);

    public List<Vehiculo> buscarPorPrecio(Double precio);

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion,Double precioMaximo);


}
