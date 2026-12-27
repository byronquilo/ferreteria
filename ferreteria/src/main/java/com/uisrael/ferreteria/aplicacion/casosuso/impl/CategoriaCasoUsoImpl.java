package com.uisrael.ferreteria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.ferreteria.aplicacion.casosuso.entradas.ICategoriaCasoUso;
import com.uisrael.ferreteria.dominio.entidades.Categoria;
import com.uisrael.ferreteria.dominio.repositorio.ICategoriaRepositorio;

public class CategoriaCasoUsoImpl implements ICategoriaCasoUso{
	private final ICategoriaRepositorio repositorio;
	
//crear constructor
	public CategoriaCasoUsoImpl(ICategoriaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Categoria guardar(Categoria categoria) {
		// TODO Auto-generated method stub
		return repositorio.guardar(categoria);
	}

	@Override
	public Categoria buscarPorId(int id_categoria) {
		// validacion
		return  repositorio.buscarPorId(id_categoria).orElseThrow(() -> new RuntimeException("Categoria no encontrado"));
	}

	@Override
	public List<Categoria> listarCategoria() {
		// TODO Auto-generated method stub
		return repositorio.listarCategoria();
	}

	@Override
	public void elminar(int id_categoria) {
		// TODO Auto-generated method stub
		repositorio.elminar(id_categoria);
		
	}

}
