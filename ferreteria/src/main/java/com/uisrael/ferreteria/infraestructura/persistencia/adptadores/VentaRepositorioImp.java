package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Venta;
import com.uisrael.ferreteria.dominio.repositorio.IVentaRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.VentaEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IventaEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IVentaJpaRepositorio;

public class VentaRepositorioImp implements IVentaRepositorio {
	private final IVentaJpaRepositorio jpaRepositorio;
	private final IventaEntityPojoMapper entityMapper;
	public VentaRepositorioImp(IVentaJpaRepositorio jpaRepositorio, IventaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Venta guardar(Venta venta) {
		VentaEntity entity = entityMapper.toEntity(venta);
		VentaEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Venta> buscarPorId(int id_venta) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_venta).map(entityMapper::toDominio);
	}

	@Override
	public List<Venta> listarVenta() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void elminar(int id_venta) {
		jpaRepositorio.deleteById(id_venta);
		
	}

	

}
