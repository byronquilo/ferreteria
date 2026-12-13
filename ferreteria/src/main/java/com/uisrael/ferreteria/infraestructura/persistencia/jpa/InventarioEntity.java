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
import lombok.Data;

@Data
@Entity
@Table(name="inventario")
public class InventarioEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_inevtario;
	private int id_producto;
	@Column(length = 11)
	private int stock_actual;
	@Column(length = 11)
	private int stock_minimo;
	@Column(length = 50)
	private String ubicacion_bodega;
	@CreationTimestamp
	@Column(name = "fecha_actualizacion", updatable = false)
	private LocalDateTime fecha_actualizacion;

}
