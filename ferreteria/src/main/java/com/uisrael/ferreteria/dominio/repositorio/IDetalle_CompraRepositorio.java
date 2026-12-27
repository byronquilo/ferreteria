package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;

public interface IDetalle_CompraRepositorio {
	Detalle_Compra guardar (Detalle_Compra detalle_compra);
	Optional<Detalle_Compra>buscarPorId (int id_detalle_compra);
	List<Detalle_Compra>listarDetalle_Compra();
	void eliminar (int id_detalle_compra);

}
