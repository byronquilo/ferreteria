package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;

public interface IDetalle_VentaRepositorio {
	Detalle_Venta guardar (Detalle_Venta detalle_venta);
	Optional<Detalle_Venta>buscarPorId(int id_detalle_venta );
	List<Detalle_Venta>listarDetalle_Venta();
	void elminar (int id_detalle_venta);

}
