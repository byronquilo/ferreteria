package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.ferreteria.dominio.entidades.Venta;

public interface IVentaCasoUso {
	Venta guardar(Venta venta);
	Venta buscarPorId(int id_venta);
	List<Venta>listarVenta();
	void elminar(int id_venta);

}
