package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Cliente;
import com.uisrael.ferreteria.dominio.repositorio.IClienteRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IClienteEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImp implements IClienteRepositorio {
	private final IClienteJpaRepositorio jpaRepositorio;
	private final IClienteEntityPojoMapper entityMapper;
	

	public ClienteRepositorioImp(IClienteJpaRepositorio jpaRepositorio, IClienteEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}
	
	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteEntity entity = entityMapper.toEntity(cliente);
		ClienteEntity guardado= jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Cliente> buscarPorId(int id_cliente) {
		  return jpaRepositorio.findById(id_cliente).map(entityMapper::toDominio);
	}

	@Override
	public List<Cliente> listarCliente() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void elminar(int id_cliente) {
		jpaRepositorio.deleteById(id_cliente);
	}

}
