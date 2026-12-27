package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Cliente;
import com.uisrael.ferreteria.presentacion.dto.ClienteRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.ProductoResponseDTO;

@Mapper(componentModel = "spring")
public interface IClientePojoDtoMapper {
	Cliente toDominio(ClienteRequestDTO dto);
	ProductoResponseDTO toResponseDto (Cliente cliente);

}
