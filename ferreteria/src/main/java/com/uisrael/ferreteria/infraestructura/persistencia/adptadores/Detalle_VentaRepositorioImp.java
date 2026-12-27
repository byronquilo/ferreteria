package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;
import com.uisrael.ferreteria.dominio.repositorio.IDetalle_VentaRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_VentaEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IDetalle_VentaEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IDetalle_VentaJpaRepositorio;

public class Detalle_VentaRepositorioImp implements IDetalle_VentaRepositorio {
	private final IDetalle_VentaJpaRepositorio jpaRepositorio;
	private final IDetalle_VentaEntityPojoMapper entityMapper;
	

	public Detalle_VentaRepositorioImp(IDetalle_VentaJpaRepositorio jpaRepositorio,
			IDetalle_VentaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Detalle_Venta guardar(Detalle_Venta detalle_venta) {
		Detalle_VentaEntity entity = entityMapper.toEntity(detalle_venta);
		Detalle_VentaEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Detalle_Venta> buscarPorId(int id_detalle_venta) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_detalle_venta).map(entityMapper::toDominio);
	}
	

	@Override
	public List<Detalle_Venta> listarDetalle_Venta() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void elminar(int id_detalle_venta) {
		jpaRepositorio.deleteById(id_detalle_venta);
		
	}

	

}
