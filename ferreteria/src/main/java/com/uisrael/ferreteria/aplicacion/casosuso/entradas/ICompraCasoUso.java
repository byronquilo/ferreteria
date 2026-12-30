package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Compra;

public interface ICompraCasoUso {
	Compra guardar (Compra compra);
	Compra buscarPorId(int idCompra);
	List<Compra>listarCompra();
	void eliminar(int idCompra);

}
