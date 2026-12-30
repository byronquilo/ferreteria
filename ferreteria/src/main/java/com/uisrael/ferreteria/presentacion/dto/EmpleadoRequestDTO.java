package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class EmpleadoRequestDTO {
	private int idEmpleado;
	private int idRol;
	private String cedula;
	private String nombre;
	private String telefono;
	private String correo;
	private BigDecimal sueldo;
	private Date fechaIngreso;
	private boolean estado;

}
