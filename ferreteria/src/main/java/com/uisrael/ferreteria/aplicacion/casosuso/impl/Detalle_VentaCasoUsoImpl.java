package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IDetalle_VentaCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;
import com.uisrael.ferreteria.dominio.repositorio.IDetalle_VentaRepositorio;

public class Detalle_VentaCasoUsoImpl implements IDetalle_VentaCasoUso{
	private final IDetalle_VentaRepositorio repositorio;

	public Detalle_VentaCasoUsoImpl(IDetalle_VentaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Detalle_Venta guardar(Detalle_Venta detalle_venta) {
		// TODO Auto-generated method stub
		return repositorio.guardar(detalle_venta);
	}
	@Override
	public Detalle_Venta buscarPorId(int id_detalle_venta) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_detalle_venta).orElseThrow(() -> new RuntimeException("Detalle Venta no encontrado"));
	}

	
	@Override
	public List<Detalle_Venta> listarDetalle_Venta() {
		// TODO Auto-generated method stub
		return repositorio.listarDetalle_Venta();
	}

	@Override
	public void elminar(int id_detalle_venta) {
		// TODO Auto-generated method stub
		repositorio.elminar(id_detalle_venta);
	}

	

	

}
