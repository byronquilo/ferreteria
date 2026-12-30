package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;

public interface IDetalle_VentaCasoUso {
	Detalle_Venta guardar (Detalle_Venta detalle_venta);
	Detalle_Venta buscarPorId(int idDetalleVenta );
	List<Detalle_Venta>listarDetalle_Venta();
	void elminar (int idDetalleVenta);

}
