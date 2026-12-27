package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Producto;
import com.uisrael.ferreteria.dominio.repositorio.IProductoRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ProductoEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.IProductoEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.IProductoJpaRepositorio;

public class ProductoRepositorioImp implements IProductoRepositorio {
	private final IProductoJpaRepositorio jpaRepositorio;
	private final IProductoEntityPojoMapper entityMapper;

	public ProductoRepositorioImp(IProductoJpaRepositorio jpaRepositorio, IProductoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Producto guardar(Producto producto) {

		ProductoEntity entity = entityMapper.toEntity(producto);
		ProductoEntity guardado =jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Producto> buscarPorId(int id_producto) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id_producto).map(entityMapper::toDominio);
	}

	@Override
	public List<Producto> listarProducto() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id_producto) {
		jpaRepositorio.deleteById(id_producto);

	}

	

}
