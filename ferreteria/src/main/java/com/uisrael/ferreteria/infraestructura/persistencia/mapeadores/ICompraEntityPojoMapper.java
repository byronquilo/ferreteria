package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Compra;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.CompraEntity;

@Mapper (componentModel = "spring")
public interface ICompraEntityPojoMapper {
	Compra toDominio (CompraEntity entity);
	CompraEntity toEntity(Compra comprapojo);

}
