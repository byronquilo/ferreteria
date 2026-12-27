package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Empleado;

public interface IEmpleadoRepositorio {
	Empleado guardar (Empleado empleado);
	Optional<Empleado>buscarPorId(int id_empleado);
	List<Empleado>listarEmpleado();
	void eliminar (int id_empleado);

}
