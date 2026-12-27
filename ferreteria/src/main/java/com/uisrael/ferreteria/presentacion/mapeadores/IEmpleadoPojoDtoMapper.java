package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Empleado;
import com.uisrael.ferreteria.presentacion.dto.EmpleadoRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.EmpleadoResponseDTO;

@Mapper (componentModel = "spring")
public interface IEmpleadoPojoDtoMapper {
	Empleado toDominio(EmpleadoRequestDTO dto);
	EmpleadoResponseDTO toResponseDto (Empleado empleado);

}
