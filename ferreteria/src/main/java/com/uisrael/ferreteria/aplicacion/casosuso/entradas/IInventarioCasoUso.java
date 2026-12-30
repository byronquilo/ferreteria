package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Inventario;

public interface IInventarioCasoUso {
	Inventario guardar (Inventario inventario);
	Inventario buscarPorId(int idInventario);
	List<Inventario>listarInventario();
	void eliminar (int idInventario);

}
