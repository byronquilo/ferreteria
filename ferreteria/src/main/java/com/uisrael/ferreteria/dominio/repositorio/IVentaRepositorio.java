package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Venta;

public interface IVentaRepositorio {
	Venta guardar(Venta venta);
	Optional<Venta>buscarPorId(int id_venta);
	List<Venta>listarVenta();
	void elminar(int id_venta);
}
