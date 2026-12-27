package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Pago;
import com.uisrael.ferreteria.presentacion.dto.PagoRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.PagoResponseDTO;

@Mapper (componentModel = "sprint")
public interface IPagoPojoDtoMapper {
	Pago toDominio(PagoRequestDTO dto);
	PagoResponseDTO toResponseDto (Pago pago);

}
