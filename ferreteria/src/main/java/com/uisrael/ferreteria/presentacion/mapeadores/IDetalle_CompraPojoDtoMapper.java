package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;
import com.uisrael.ferreteria.presentacion.dto.Detalle_CompraRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.Detalle_CompraResponseDTO;

@Mapper (componentModel = "sprint")
public interface IDetalle_CompraPojoDtoMapper {
	Detalle_Compra todominio(Detalle_CompraRequestDTO dto);
	Detalle_CompraResponseDTO toResponseDto(Detalle_Compra detalle_compra);

}
