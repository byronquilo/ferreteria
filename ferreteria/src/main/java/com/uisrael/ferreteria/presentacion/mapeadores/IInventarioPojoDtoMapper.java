package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Inventario;
import com.uisrael.ferreteria.presentacion.dto.InventarioRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.InventarioResponseDTO;

@Mapper(componentModel = "spring")
public interface IInventarioPojoDtoMapper {
	Inventario toDominio(InventarioRequestDTO dto);
	InventarioResponseDTO toResponse(Inventario inventario);

}
