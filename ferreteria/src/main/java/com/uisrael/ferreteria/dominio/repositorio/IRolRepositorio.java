package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Rol;

public interface IRolRepositorio {
	Rol guardar(Rol rol);
	Optional<Rol>buscarPorId (int id_rol);
	List<Rol>listarRol();
	void eliminar (int id_rol);
}
