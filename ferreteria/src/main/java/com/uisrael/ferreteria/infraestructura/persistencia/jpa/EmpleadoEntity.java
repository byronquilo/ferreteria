package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
	@ManyToOne
	@JoinColumn(name = "id_rol", nullable = false)
	private RolEntity rol;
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
	@CreationTimestamp
	@Column(name = "fecha_ingreso", updatable = false)
	private LocalDateTime fecha_ingreso;
	@Column(name = "estado")// se le asigna al esto activo o inactivo 
	private boolean estado = true;// por defecto queda activo
}
