package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Rol;
import com.uisrael.ferreteria.dominio.repositorio.IRolRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.RolEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IRolEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IRolJpaRepositorio;

public class RolRepositorioImp implements IRolRepositorio{
	private final IRolJpaRepositorio jpaRepositorio;
	private final IRolEntityPojoMapper entityMapper;

	public RolRepositorioImp(IRolJpaRepositorio jpaRepositorio, IRolEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Rol guardar(Rol rol) {
		RolEntity entity=entityMapper.toEntity(rol);
		RolEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Rol> buscarPorId(int id_rol) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_rol).map(entityMapper::toDominio);
	}


	@Override
	public List<Rol> listarRol() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_rol) {
		jpaRepositorio.deleteById(id_rol);
		
	}

	
}
