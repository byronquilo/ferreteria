package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Rol;

public interface IRolCasoUso {
	Rol guardar(Rol rol);
	Rol buscarPorId (int idRol);
	List<Rol>listarRol();
	void eliminar (int idRol);

}
