package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Producto;
import com.uisrael.ferreteria.presentacion.dto.ProductoRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.ProductoResponseDTO;

@Mapper(componentModel = "spring")
public interface IProdutoPojoDtoMapper {
	Producto toDominio  (ProductoRequestDTO dto);
	ProductoResponseDTO toResponseDto (Producto producto);
}
