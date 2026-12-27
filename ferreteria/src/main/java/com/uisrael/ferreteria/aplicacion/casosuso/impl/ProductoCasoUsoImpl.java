package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IProductoCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Producto;
import com.uisrael.ferreteria.dominio.repositorio.IProductoRepositorio;

public class ProductoCasoUsoImpl implements IProductoCasoUso {
	private final IProductoRepositorio repositorio;

	public ProductoCasoUsoImpl(IProductoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Producto guardar(Producto producto) {
		// TODO Auto-generated method stub
		return repositorio.guardar(producto);
	}

	@Override
	public Producto buscaPorId(int id_producto) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_producto).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}

	@Override
	public List<Producto> listarProducto() {
		// TODO Auto-generated method stub
		return repositorio.listarProducto();
	}

	@Override
	public void eliminar(int id_producto) {
		// TODO Auto-generated method stub
		repositorio.eliminar(id_producto);
	}

}
