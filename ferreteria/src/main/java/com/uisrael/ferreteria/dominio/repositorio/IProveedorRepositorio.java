package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Proveedor;

public interface IProveedorRepositorio {
	Proveedor guardar (Proveedor proveedor);
	Optional<Proveedor>buscarPorId(int idProveedor);
	List<Proveedor>listarProveedor();
	void eliminar (int idProveedor);

}
