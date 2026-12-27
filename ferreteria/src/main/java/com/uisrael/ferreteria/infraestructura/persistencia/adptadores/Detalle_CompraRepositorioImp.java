package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;
import com.uisrael.ferreteria.dominio.repositorio.IDetalle_CompraRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_CompraEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IDetalle_CompraEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IDetalle_CompraJpaRepositorio;

public class Detalle_CompraRepositorioImp implements IDetalle_CompraRepositorio{
	private final IDetalle_CompraJpaRepositorio jpaRepositorio;
	private final IDetalle_CompraEntityPojoMapper entityMapper;
	

	public Detalle_CompraRepositorioImp(IDetalle_CompraJpaRepositorio jpaRepositorio,
			IDetalle_CompraEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Detalle_Compra guardar(Detalle_Compra detalle_compra) {
		Detalle_CompraEntity entity = entityMapper.toEntity(detalle_compra);
		Detalle_CompraEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Detalle_Compra> buscarPorId(int id_detalle_compra) {
		return jpaRepositorio.findById(id_detalle_compra).map(entityMapper::toDominio);
	}

	@Override
	public List<Detalle_Compra> listarDetalle_Compra() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_detalle_compra) {
		jpaRepositorio.deleteById(id_detalle_compra);
		
	}

}
