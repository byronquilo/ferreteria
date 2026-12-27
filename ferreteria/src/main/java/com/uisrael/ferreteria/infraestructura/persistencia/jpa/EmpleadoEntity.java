package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.Data;
@Data
@Entity
@Table(name="empleado")
public class EmpleadoEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_empleado;
	private int id_rol;
	@Column(length = 10)
	private String cedula;
	@Column(length = 80)
	private String nombre;
	@Column(length = 13)
	private String telefono;
	@Email(message = "Ingrese un correo válido")//obliga que tenga un @
	@Column(length = 80, unique = true, nullable = false)//no deja repetir nullabe nopuede quedar vacio
	private String correo;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal sueldo;
	private Date fecha_ingreso;
	private boolean estado;
}
