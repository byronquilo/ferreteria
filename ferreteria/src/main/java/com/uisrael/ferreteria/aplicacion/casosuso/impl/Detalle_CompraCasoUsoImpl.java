package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IDetalle_CompraCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;
import com.uisrael.ferreteria.dominio.repositorio.IDetalle_CompraRepositorio;

public class Detalle_CompraCasoUsoImpl implements IDetalle_CompraCasoUso{
	private final IDetalle_CompraRepositorio repositorio;
	

	public Detalle_CompraCasoUsoImpl(IDetalle_CompraRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Detalle_Compra guardar(Detalle_Compra detalle_compra) {
		// TODO Auto-generated method stub
		return repositorio.guardar(detalle_compra);
	}

	@Override
	public Detalle_Compra buscarPorId(int id_detalle_compra) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_detalle_compra).orElseThrow(() -> new RuntimeException("Detalle Compra no encontrado"));
	}

	@Override
	public List<Detalle_Compra> listarDetalle_Compra() {
		// TODO Auto-generated method stub
		return repositorio.listarDetalle_Compra();
	}

	@Override
	public void eliminar(int id_detalle_compra) {
		// TODO Auto-generated method stub
		repositorio.eliminar(id_detalle_compra);
	}

}
