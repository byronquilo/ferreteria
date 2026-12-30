package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IInventarioCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Inventario;
import com.uisrael.ferreteria.dominio.repositorio.IInventarioRepositorio;

public class InventarioCasoUsoImpl implements IInventarioCasoUso{
	private final IInventarioRepositorio repositorio;
	

	public InventarioCasoUsoImpl(IInventarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Inventario guardar(Inventario inventario) {
		// TODO Auto-generated method stub
		return repositorio.guardar(inventario);
	}

	@Override
	public Inventario buscarPorId(int idInventario) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idInventario).orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
	}

	@Override
	public List<Inventario> listarInventario() {
		// TODO Auto-generated method stub
		return repositorio.listarInventario();
	}

	@Override
	public void eliminar(int idInventario) {
		// TODO Auto-generated method stub
		repositorio.eliminar(idInventario);
	}

}
