package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Compra;
import com.uisrael.ferreteria.presentacion.dto.CompraRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.CompraResponseDTO;

@Mapper (componentModel = "spring")
public interface ICompraPojoDtoMapper {
	Compra toDominio(CompraRequestDTO dto);
	CompraResponseDTO toResponseDto (Compra compra);

}
