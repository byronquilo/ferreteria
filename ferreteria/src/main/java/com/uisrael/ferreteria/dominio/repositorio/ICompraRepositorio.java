package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Compra;

public interface ICompraRepositorio {
	Compra guardar (Compra compra);
	Optional<Compra> buscarPorId(int id_compra);
	List<Compra>listarCompra();
	void eliminar(int id_compra);

}
