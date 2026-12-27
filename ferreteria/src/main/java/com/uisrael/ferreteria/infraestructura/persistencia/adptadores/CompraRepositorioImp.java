package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Compra;
import com.uisrael.ferreteria.dominio.repositorio.ICompraRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.CompraEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.ICompraEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.ICompraJpaRepositorio;

public class CompraRepositorioImp implements ICompraRepositorio {
	private final ICompraJpaRepositorio jpaRepositorio;
	private final ICompraEntityPojoMapper entityMapper;
	
	

	public CompraRepositorioImp(ICompraJpaRepositorio jpaRepositorio, ICompraEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Compra guardar(Compra compra) {
		CompraEntity entity = entityMapper.toEntity(compra);
		CompraEntity guardado= jpaRepositorio.save(entity);		
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Compra> buscarPorId(int id_compra) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_compra).map(entityMapper::toDominio);
	}

	@Override
	public List<Compra> listarCompra() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_compra) {
		jpaRepositorio.deleteById(id_compra);
		
	}

}
