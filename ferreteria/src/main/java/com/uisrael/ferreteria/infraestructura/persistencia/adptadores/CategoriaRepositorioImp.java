package com.uisrael.ferreteria.infraestructura.persistencia.adptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Categoria;
import com.uisrael.ferreteria.dominio.repositorio.ICategoriaRepositorio;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.CategoriaEntity;
import com.uisrael.ferreteria.infraestructura.persistencia.mapeadores.ICategoriaEntityPojoMapper;
import com.uisrael.ferreteria.infraestructura.repositorios.ICategoriaJpaRepositorio;

public class CategoriaRepositorioImp implements ICategoriaRepositorio {
	private final ICategoriaJpaRepositorio jpaRepositorio;
	private final ICategoriaEntityPojoMapper entityMapper;
	//generamos el constructor
	public CategoriaRepositorioImp(ICategoriaJpaRepositorio jpaRepositorio, ICategoriaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Categoria guardar(Categoria categoria) {
		CategoriaEntity entity= entityMapper.toEntity(categoria);//trasformo pojo a entity bd
		CategoriaEntity guardado= jpaRepositorio.save(entity);// inserto en la bd y retorno registro
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Categoria> buscarPorId(int idCategoria) {
		return jpaRepositorio.findById(idCategoria).map(entityMapper::toDominio);
	}

	@Override
	public List<Categoria> listarCategoria() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void elminar(int idCategoria) {
		// TODO Auto-generated method stub
		jpaRepositorio.deleteById(idCategoria);
		
	}

	

}
