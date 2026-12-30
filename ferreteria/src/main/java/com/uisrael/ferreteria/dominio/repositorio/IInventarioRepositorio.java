package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Inventario;

public interface IInventarioRepositorio {
	Inventario guardar (Inventario inventario);
	Optional<Inventario>buscarPorId(int idInventario);
	List<Inventario>listarInventario();
	void eliminar (int idInventario);
	

}
