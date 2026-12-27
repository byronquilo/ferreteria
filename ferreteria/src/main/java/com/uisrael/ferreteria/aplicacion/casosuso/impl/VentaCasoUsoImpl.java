package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IVentaCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Venta;
import com.uisrael.ferreteria.dominio.repositorio.IVentaRepositorio;

public class VentaCasoUsoImpl implements IVentaCasoUso{
	private final IVentaRepositorio repositorio; 

	

	public VentaCasoUsoImpl(IVentaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Venta guardar(Venta venta) {
		// TODO Auto-generated method stub
		return repositorio.guardar(venta);
	}

	@Override
	public Venta buscarPorId(int id_venta) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_venta).orElseThrow(() -> new RuntimeException("Venta no encontrado"));
	}

	@Override
	public List<Venta> listarVenta() {
		// TODO Auto-generated method stub
		return repositorio.listarVenta();
	}

	@Override
	public void elminar(int id_venta) {
		// TODO Auto-generated method stub
		repositorio.elminar(id_venta);
	}

}
