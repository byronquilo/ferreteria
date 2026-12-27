package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Proveedor;
import com.uisrael.ferreteria.dominio.repositorio.IProveedorRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ProveedorEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IProveedorEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IProveedorJpaRepositorio;

public class ProveedorRepositorioImp implements IProveedorRepositorio {
	private final IProveedorJpaRepositorio jpaRepositorio;
	private final IProveedorEntityPojoMapper entityMapper;
	


	public ProveedorRepositorioImp(IProveedorJpaRepositorio jpaRepositorio, IProveedorEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Proveedor guardar(Proveedor proveedor) {
		ProveedorEntity entity = entityMapper.toEntity(proveedor);
		ProveedorEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Proveedor> buscarPorId(int id_proveedor) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_proveedor).map(entityMapper::toDominio);
	}

	@Override
	public List<Proveedor> listarProveedor() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_proveedor) {
		jpaRepositorio.deleteById(id_proveedor);
		
	}

	

}
