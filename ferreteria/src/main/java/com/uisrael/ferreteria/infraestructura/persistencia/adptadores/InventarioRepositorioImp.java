package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Inventario;
import com.uisrael.ferreteria.dominio.repositorio.IInventarioRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.InventarioEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IInventarioEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IInventarioJpaRepositorio;

public class InventarioRepositorioImp implements IInventarioRepositorio {
	private final IInventarioJpaRepositorio jpaRepositorio;
	private final IInventarioEntityPojoMapper entityMapper;
	

	

	public InventarioRepositorioImp(IInventarioJpaRepositorio jpaRepositorio,
			IInventarioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Inventario guardar(Inventario inventario) {
		InventarioEntity entity= entityMapper.toEntity(inventario);
		InventarioEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Inventario> buscarPorId(int id_inevtario) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_inevtario).map(entityMapper::toDominio);
	}

	@Override
	public List<Inventario> listarInventario() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_inevtario) {
		jpaRepositorio.deleteById(id_inevtario);	
	}

}
