package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class EmpleadoRequestDTO {
	private int id_empleado;
	private int id_rol;
	private String cedula;
	@NotBlank
	private String nombre;
	private String telefono;
	private String correo;
	private BigDecimal sueldo;
	private Date fecha_ingreso;
	private boolean estado;

}
