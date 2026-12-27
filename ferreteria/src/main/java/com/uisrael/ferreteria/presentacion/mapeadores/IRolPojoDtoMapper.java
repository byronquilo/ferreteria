package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Rol;
import com.uisrael.ferreteria.presentacion.dto.RolRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.RolResponseDTO;

@Mapper(componentModel = "spring")
public interface IRolPojoDtoMapper {
	Rol toDominio (RolRequestDTO dto);
	RolResponseDTO toResponseDto (Rol rol);

}
