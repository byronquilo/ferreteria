package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.ferreteria.dominio.entidades.Proveedor;

public interface IProveedorCasoUso {
	Proveedor guardar (Proveedor proveedor);
	Proveedor buscarPorId(int idProveedor);
	List<Proveedor>listarProveedor();
	void eliminar (int idProveedor);

}
