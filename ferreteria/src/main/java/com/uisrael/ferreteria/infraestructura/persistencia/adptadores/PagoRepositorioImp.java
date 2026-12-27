package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Pago;
import com.uisrael.ferreteria.dominio.repositorio.IPagoRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.PagoEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IPagoEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IpagoJpaRepositorio;

public class PagoRepositorioImp implements IPagoRepositorio{
	private final IpagoJpaRepositorio jpaRepositorio;
	private final IPagoEntityPojoMapper entityMapper;
	

	public PagoRepositorioImp(IpagoJpaRepositorio jpaRepositorio, IPagoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Pago guardar(Pago pago) {
		PagoEntity entity= entityMapper.toEntity(pago);
		PagoEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Pago> buscarPorId(int id_pago) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_pago).map(entityMapper::toDominio);
	}

	@Override
	public List<Pago> listarPago() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void elminar(int id_pago) {
		jpaRepositorio.deleteById(id_pago);
		
	}

	

	

}
