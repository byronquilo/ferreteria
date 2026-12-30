package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.ICompraCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Compra;
import com.uisrael.ferreteria.dominio.repositorio.ICompraRepositorio;

public class CompraCasoUsoImpl implements ICompraCasoUso {
	private final ICompraRepositorio repositorio;
	

	public CompraCasoUsoImpl(ICompraRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Compra guardar(Compra compra) {
		// TODO Auto-generated method stub
		return repositorio.guardar(compra);
	}

	@Override
	public Compra buscarPorId(int idCompra) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idCompra).orElseThrow(() -> new RuntimeException("Compra no encontrado"));
	}

	@Override
	public List<Compra> listarCompra() {
		// TODO Auto-generated method stub
		return repositorio.listarCompra();
	}

	@Override
	public void eliminar(int idCompra) {
		// TODO Auto-generated method stub
		repositorio.eliminar(idCompra);
	}

}
