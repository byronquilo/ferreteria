package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.ferreteria.dominio.entidades.Categoria;

public interface ICategoriaCasoUso {
	Categoria guardar(Categoria categoria);
	Categoria buscarPorId(int idCategoria);
	List<Categoria>listarCategoria();
	void elminar (int idCategoria );

}
