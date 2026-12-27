package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Empleado;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.EmpleadoEntity;

@Mapper(componentModel = "spring")
public interface IEmpleadoEntityPojoMapper {
	Empleado toDominio (EmpleadoEntity entity);
	EmpleadoEntity toEntity (Empleado empleadopojo);

}
