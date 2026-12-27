package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Pago;

public interface IPagoCasoUso {
	Pago guardar (Pago pago);
	Pago buscarPorId (int id_pago);
	List<Pago>listarPago();
	void elminar (int id_pago);

}
