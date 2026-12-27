package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Proveedor;

public interface IProveedorRepositorio {
	Proveedor guardar (Proveedor proveedor);
	Optional<Proveedor>buscarPorId(int id_proveedor);
	List<Proveedor>listarProveedor();
	void eliminar (int id_proveedor);

}
