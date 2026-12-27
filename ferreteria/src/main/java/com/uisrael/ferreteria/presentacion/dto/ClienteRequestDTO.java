package com.uisrael.ferreteria.presentacion.dto;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class ClienteRequestDTO {
	private int id_cliente;
	@NotBlank
	private String identificacion;
	private String nombre;
	private String telefono;
	private String correo;
	private String direccion;	
	private Date fecha_registro;

}
