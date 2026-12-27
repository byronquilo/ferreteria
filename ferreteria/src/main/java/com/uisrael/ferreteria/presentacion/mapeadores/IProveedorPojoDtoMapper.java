package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Proveedor;
import com.uisrael.ferreteria.presentacion.dto.ProveedorResponseDTO;

@Mapper (componentModel = "spring")
public interface IProveedorPojoDtoMapper {
	Proveedor toDominio(ProveedorResponseDTO dto);
	ProveedorResponseDTO toResponseDto(Proveedor proveedor);

}
