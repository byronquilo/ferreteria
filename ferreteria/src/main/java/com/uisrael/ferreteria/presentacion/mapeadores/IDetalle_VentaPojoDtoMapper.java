package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;
import com.uisrael.ferreteria.presentacion.dto.Detalle_VentaRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.Detalle_ventaResponseDTO;

@Mapper(componentModel = "sprint")
public interface IDetalle_VentaPojoDtoMapper {
	Detalle_Venta toDominio(Detalle_VentaRequestDTO dto);
	Detalle_ventaResponseDTO toResponseDto(Detalle_Venta detalle_venta);

}
