package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Venta;
import com.uisrael.ferreteria.presentacion.dto.VentaRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.VentaResponseDTO;
@Mapper(componentModel = "spring")
public interface IVentaPojoDtoMapper {
	Venta toDominio(VentaRequestDTO dto);
	VentaResponseDTO toResponseDto(Venta venta);
}
