package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IProveedorCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Proveedor;
import com.uisrael.ferreteria.dominio.repositorio.IProveedorRepositorio;

public class ProveedorCasoUsoImpl implements IProveedorCasoUso {
	private final IProveedorRepositorio repositorio;
	

	public ProveedorCasoUsoImpl(IProveedorRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Proveedor guardar(Proveedor proveedor) {
		// TODO Auto-generated method stub
		return repositorio.guardar(proveedor);
	}

	@Override
	public Proveedor buscarPorId(int id_proveedor) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_proveedor).orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
	}

	@Override
	public List<Proveedor> listarProveedor() {
		// TODO Auto-generated method stub
		return repositorio.listarProveedor();
	}

	@Override
	public void eliminar(int id_proveedor) {
		// TODO Auto-generated method stub
		repositorio.eliminar(id_proveedor);
	}

}
