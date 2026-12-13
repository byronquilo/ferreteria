package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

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
@Table(name="cliente")
public class ClienteEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_cliente;
	@Column(length = 80)
	private String identificacion;
	@Column(length = 80)
	private String nombre;
	@Column(length = 13)
	private String telefono;
	@Email(message = "Ingrese un correo válido")//obliga que tenga un @
	@Column(length = 80, unique = true, nullable = false)//no deja repetir nullabe nopuede quedar vacio
	private String correo;
	@Column(length = 80)
	private String direccion;
	@CreationTimestamp
	@Column(name = "fecha_registro", updatable = false)
	private LocalDateTime fecha_registro;
}
