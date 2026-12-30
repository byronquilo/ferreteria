package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;



import com.uisrael.ferreteria.dominio.entidades.Producto;

public interface IProductoCasoUso {
	Producto guardar (Producto producto);
	Producto buscaPorId(int idProducto);
	List<Producto>listarProducto();
	void eliminar (int idProducto);

}
