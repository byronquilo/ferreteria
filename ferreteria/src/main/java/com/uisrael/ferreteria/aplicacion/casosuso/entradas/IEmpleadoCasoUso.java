package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Empleado;

public interface IEmpleadoCasoUso {
	Empleado guardar (Empleado empleado);
	Empleado buscarPorId(int id_empleado);
	List<Empleado>listarEmpleado();
	void eliminar (int id_empleado);

}
