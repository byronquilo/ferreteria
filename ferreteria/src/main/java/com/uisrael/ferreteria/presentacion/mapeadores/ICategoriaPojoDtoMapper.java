package com.uisrael.ferreteria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Categoria;
import com.uisrael.ferreteria.presentacion.dto.CategoriaRequestDTO;
import com.uisrael.ferreteria.presentacion.dto.ProductoResponseDTO;

@Mapper (componentModel = "spring")
public interface ICategoriaPojoDtoMapper {
	Categoria toDominio (CategoriaRequestDTO dto);// desde la web al api desde la entidad
	ProductoResponseDTO toResponsedto(Categoria categoria);// api pojo al DTO

}
