package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Empleado;
import com.uisrael.ferreteria.dominio.repositorio.IEmpleadoRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.EmpleadoEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IEmpleadoEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IEmpleadoJpaRepositorio;

public class EmpleadoRepositorioImp implements IEmpleadoRepositorio {
	private final IEmpleadoJpaRepositorio jpaRepositorio;
	private final IEmpleadoEntityPojoMapper entityMapper;
	

	public EmpleadoRepositorioImp(IEmpleadoJpaRepositorio jpaRepositorio, IEmpleadoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		EmpleadoEntity entity= entityMapper.toEntity(empleado);
		EmpleadoEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Empleado> buscarPorId(int id_empleado) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_empleado).map(entityMapper:: toDominio);
	}

	@Override
	public List<Empleado> listarEmpleado() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_empleado) {
		jpaRepositorio.deleteById(id_empleado);
		
	}

}
