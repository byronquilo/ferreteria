package com.uisrael.ferreteria.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaRequestDTO {
	private int id_categoria;
	@NotBlank
	private String nombre;
	private String descripcion;

}
