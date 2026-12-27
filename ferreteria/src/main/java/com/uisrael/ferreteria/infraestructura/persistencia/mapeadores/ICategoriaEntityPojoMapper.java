package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Categoria;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.CategoriaEntity;

@Mapper(componentModel = "spring")
public interface ICategoriaEntityPojoMapper {
	Categoria toDominio(CategoriaEntity entity);//mapeando entity y pojo
	CategoriaEntity toEntity(Categoria categoriapojo);//mapeo de nuestro pojo a entity--base de datos
}
