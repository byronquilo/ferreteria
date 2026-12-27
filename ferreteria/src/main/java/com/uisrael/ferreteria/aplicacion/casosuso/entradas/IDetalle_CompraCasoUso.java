package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;

public interface IDetalle_CompraCasoUso {
	Detalle_Compra guardar (Detalle_Compra detalle_compra);
	Detalle_Compra buscarPorId (int id_detalle_compra);
	List<Detalle_Compra>listarDetalle_Compra();
	void eliminar (int id_detalle_compra);

}
