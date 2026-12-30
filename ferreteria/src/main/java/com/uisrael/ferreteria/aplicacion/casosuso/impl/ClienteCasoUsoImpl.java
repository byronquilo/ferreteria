package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.IClienteCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Cliente;
import com.uisrael.ferreteria.dominio.repositorio.IClienteRepositorio;

public class ClienteCasoUsoImpl implements IClienteCasoUso {
	private final IClienteRepositorio repositorio;
	

	public ClienteCasoUsoImpl(IClienteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		// TODO Auto-generated method stub
		return repositorio.guardar(cliente);
	}

	@Override
	public Cliente buscarPorId(int idCliente) {
		// TODO Auto-generated method stub
		return  repositorio.buscarPorId(idCliente).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
	}

	@Override
	public List<Cliente> listarCliente() {
		// TODO Auto-generated method stub
		return repositorio.listarCliente();
	}

	@Override
	public void elminar(int idCliente) {
		// TODO Auto-generated method stub
		repositorio.elminar(idCliente);
	}

}
