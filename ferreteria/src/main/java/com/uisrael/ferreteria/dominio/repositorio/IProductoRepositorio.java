package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Producto;

public interface IProductoRepositorio {
	Producto guardar (Producto producto);
	Optional<Producto>buscarPorId(int id_producto);
	List<Producto>listarProducto();
	void eliminar (int id_producto);
}
