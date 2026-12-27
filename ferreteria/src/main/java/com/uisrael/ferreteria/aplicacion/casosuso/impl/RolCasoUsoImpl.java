package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IRolCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Rol;
import com.uisrael.ferreteria.dominio.repositorio.IRolRepositorio;

public class RolCasoUsoImpl implements IRolCasoUso {
	private final IRolRepositorio repositorio;
	

	public RolCasoUsoImpl(IRolRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Rol guardar(Rol rol) {
		// TODO Auto-generated method stub
		return repositorio.guardar(rol);
	}

	@Override
	public Rol buscarPorId(int id_rol) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_rol).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}

	@Override
	public List<Rol> listarRol() {
		// TODO Auto-generated method stub
		return repositorio.listarRol();
	}

	@Override
	public void eliminar(int id_rol) {
		// TODO Auto-generated method stub
		repositorio.eliminar(id_rol);
	}

}
