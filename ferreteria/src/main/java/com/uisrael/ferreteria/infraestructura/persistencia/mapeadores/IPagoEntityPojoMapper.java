package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Pago;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.PagoEntity;

@Mapper (componentModel = "spring")
public interface IPagoEntityPojoMapper {
	Pago toDominio(PagoEntity entity);
	PagoEntity toEntity (Pago pagopojo);

}
