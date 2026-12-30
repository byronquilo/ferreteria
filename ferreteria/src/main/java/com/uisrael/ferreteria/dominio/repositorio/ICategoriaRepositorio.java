package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Categoria;

public interface ICategoriaRepositorio {

	Categoria guardar(Categoria categoria);
	Optional<Categoria> buscarPorId(int idCategoria);
	List<Categoria>listarCategoria();
	void elminar (int idCategoria );
}
