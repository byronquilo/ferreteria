package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Producto;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ProductoEntity;

@Mapper (componentModel = "spring")
public interface IProductoEntityPojoMapper {
	Producto toDominio (ProductoEntity entity);
	ProductoEntity toEntity (Producto productopojo);

}
