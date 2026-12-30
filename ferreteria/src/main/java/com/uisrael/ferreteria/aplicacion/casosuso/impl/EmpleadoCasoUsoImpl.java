package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IEmpleadoCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Empleado;
import com.uisrael.ferreteria.dominio.repositorio.IEmpleadoRepositorio;


public class EmpleadoCasoUsoImpl implements IEmpleadoCasoUso {
	private final IEmpleadoRepositorio repositorio;
	

	public EmpleadoCasoUsoImpl(IEmpleadoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		// TODO Auto-generated method stub
		return repositorio.guardar(empleado);
	}

	@Override
	public Empleado buscarPorId(int idEmpleado) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idEmpleado).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}

	@Override
	public List<Empleado> listarEmpleado() {
		// TODO Auto-generated method stub
		return repositorio.listarEmpleado();
	}

	@Override
	public void eliminar(int idEmpleado) {
		// TODO Auto-generated method stub
		repositorio.eliminar(idEmpleado);
	}

}
