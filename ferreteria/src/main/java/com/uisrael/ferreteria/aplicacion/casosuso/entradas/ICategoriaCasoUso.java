package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.ferreteria.dominio.entidades.Categoria;

public interface ICategoriaCasoUso {
	Categoria guardar(Categoria categoria);
	Categoria buscarPorId(int id_categoria);
	List<Categoria>listarCategoria();
	void elminar (int id_categoria );

}
