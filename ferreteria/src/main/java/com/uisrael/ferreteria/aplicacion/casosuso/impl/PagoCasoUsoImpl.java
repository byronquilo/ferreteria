package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IPagoCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Pago;
import com.uisrael.ferreteria.dominio.repositorio.IPagoRepositorio;

public class PagoCasoUsoImpl implements IPagoCasoUso {
	private final IPagoRepositorio repositorio;

	public PagoCasoUsoImpl(IPagoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Pago guardar(Pago pago) {
		// TODO Auto-generated method stub
		return repositorio.guardar(pago);
	}

	@Override
	public Pago buscarPorId(int id_pago) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id_pago).orElseThrow(() -> new RuntimeException("Pago no encontrado"));
	}

	@Override
	public List<Pago> listarPago() {
		// TODO Auto-generated method stub
		return repositorio.listarPago();
	}

	@Override
	public void elminar(int id_pago) {
		// TODO Auto-generated method stub
		repositorio.elminar(id_pago);

	}

}
